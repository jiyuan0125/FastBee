package com.fastbee.iot.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.fastbee.common.core.redis.RedisCache;
import com.fastbee.common.utils.DateUtils;
import com.fastbee.common.utils.StringUtils;
import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.domain.AlertRule;
import com.fastbee.iot.domain.Device;
import com.fastbee.iot.mapper.AlertLogMapper;
import com.fastbee.iot.mapper.AlertRuleMapper;
import com.fastbee.iot.mapper.DeviceMapper;
import com.fastbee.iot.service.IAlertService;
import com.yomahub.liteflow.builder.LiteFlowNodeBuilder;
import com.yomahub.liteflow.builder.el.LiteFlowChainELBuilder;
import com.yomahub.liteflow.flow.LiteflowResponse;
import com.yomahub.liteflow.core.FlowExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 告警服务实现类
 *
 * @author system
 * @date 2026-04-16
 */
@Service
public class AlertServiceImpl implements IAlertService {

    private static final Logger log = LoggerFactory.getLogger(AlertServiceImpl.class);

    @Autowired
    private AlertRuleMapper alertRuleMapper;

    @Autowired
    private AlertLogMapper alertLogMapper;

    @Autowired
    private DeviceMapper deviceMapper;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private FlowExecutor flowExecutor;

    // 告警规则缓存
    private Map<Long, List<AlertRule>> deviceRuleCache = new ConcurrentHashMap<>();
    private Map<Long, List<AlertRule>> productRuleCache = new ConcurrentHashMap<>();

    /**
     * 初始化告警规则缓存
     */
    @PostConstruct
    public void init() {
        // 加载所有启用的告警规则
        AlertRule alertRule = new AlertRule();
        alertRule.setEnable(1);
        List<AlertRule> rules = alertRuleMapper.selectAlertRuleList(alertRule);
        
        // 按设备和产品分组缓存
        for (AlertRule rule : rules) {
            if (rule.getDeviceId() != null) {
                List<AlertRule> deviceRules = deviceRuleCache.getOrDefault(rule.getDeviceId(), new java.util.ArrayList<>());
                deviceRules.add(rule);
                deviceRuleCache.put(rule.getDeviceId(), deviceRules);
            } else if (rule.getProductId() != null) {
                List<AlertRule> productRules = productRuleCache.getOrDefault(rule.getProductId(), new java.util.ArrayList<>());
                productRules.add(rule);
                productRuleCache.put(rule.getProductId(), productRules);
            }
        }
        log.info("告警规则缓存初始化完成，设备规则数：{}", deviceRuleCache.size());
        log.info("告警规则缓存初始化完成，产品规则数：{}", productRuleCache.size());
    }

    /**
     * 处理设备上报数据，检测告警
     *
     * @param deviceId 设备ID
     * @param productId 产品ID
     * @param thingsModelData 物模型数据
     */
    @Override
    public void processDeviceData(Long deviceId, Long productId, JSONObject thingsModelData) {
        try {
            // 构建告警检测链路
            String chainName = "alertChain_" + deviceId;
            String el = "THEN(alertDetector)";
            
            // 动态构建规则链
            LiteFlowChainELBuilder.createChain().setChainName(chainName).setEL(el).build();
            
            // 构建告警检测组件
            LiteFlowNodeBuilder.createScriptNode().setId("alertDetector")
                    .setName("告警检测器")
                    .setScript(buildAlertDetectScript(deviceId, productId, thingsModelData))
                    .build();
            
            // 执行告警检测
            LiteflowResponse response = flowExecutor.execute2Resp(chainName, null);
            if (!response.isSuccess()) {
                log.error("告警检测执行失败：{}", response.getMessage());
            }
        } catch (Exception e) {
            log.error("告警检测处理异常", e);
        }
    }

    /**
     * 构建告警检测脚本
     */
    private String buildAlertDetectScript(Long deviceId, Long productId, JSONObject thingsModelData) {
        StringBuilder script = new StringBuilder();
        script.append("import com.alibaba.fastjson2.JSONObject;\n");
        script.append("import com.fastbee.iot.service.impl.AlertServiceImpl;\n");
        script.append("import org.springframework.context.ApplicationContext;\n");
        script.append("import org.springframework.context.support.ClassPathXmlApplicationContext;\n");
        script.append("\n");
        script.append("// 获取告警服务实例\n");
        script.append("ApplicationContext context = new ClassPathXmlApplicationContext();\n");
        script.append("AlertServiceImpl alertService = context.getBean(AlertServiceImpl.class);\n");
        script.append("\n");
        script.append("// 执行告警检测\n");
        script.append("alertService.detectAlerts(").append(deviceId).append(", ").append(productId).append(", thingsModelData);\n");
        return script.toString();
    }

    /**
     * 检测告警
     */
    public void detectAlerts(Long deviceId, Long productId, JSONObject thingsModelData) {
        // 获取设备信息
        Device device = deviceMapper.selectDeviceByDeviceId(deviceId);
        if (device == null) {
            log.error("设备不存在：{}", deviceId);
            return;
        }
        
        // 获取设备级别的告警规则
        List<AlertRule> deviceRules = getDeviceRules(deviceId);
        // 获取产品级别的告警规则
        List<AlertRule> productRules = getProductRules(productId);
        
        // 合并规则
        deviceRules.addAll(productRules);
        
        // 遍历规则进行检测
        for (AlertRule rule : deviceRules) {
            if (rule.getEnable() != 1) {
                continue;
            }
            
            String identifier = rule.getIdentifier();
            if (!thingsModelData.containsKey(identifier)) {
                continue;
            }
            
            Object value = thingsModelData.get(identifier);
            if (value == null) {
                continue;
            }
            
            // 检测是否触发告警
            if (isAlertTriggered(rule, value)) {
                // 生成告警记录
                createAlertLog(device, rule, value);
            }
        }
    }

    /**
     * 判断是否触发告警
     */
    private boolean isAlertTriggered(AlertRule rule, Object value) {
        String operator = rule.getOperator();
        String threshold = rule.getThreshold();
        
        try {
            switch (operator) {
                case "大于":
                    return compareValue(value, threshold) > 0;
                case "小于":
                    return compareValue(value, threshold) < 0;
                case "等于":
                    return compareValue(value, threshold) == 0;
                case "介于":
                    String[] range = threshold.split(",");
                    if (range.length == 2) {
                        double min = Double.parseDouble(range[0]);
                        double max = Double.parseDouble(range[1]);
                        double val = Double.parseDouble(value.toString());
                        return val >= min && val <= max;
                    }
                    return false;
                default:
                    return false;
            }
        } catch (Exception e) {
            log.error("告警规则比较异常", e);
            return false;
        }
    }

    /**
     * 比较值
     */
    private int compareValue(Object value, String threshold) {
        double val = Double.parseDouble(value.toString());
        double thresh = Double.parseDouble(threshold);
        return Double.compare(val, thresh);
    }

    /**
     * 创建告警记录
     */
    @Transactional
    private void createAlertLog(Device device, AlertRule rule, Object value) {
        AlertLog alertLog = new AlertLog();
        alertLog.setDeviceId(device.getDeviceId());
        alertLog.setDeviceName(device.getDeviceName());
        alertLog.setRuleId(rule.getRuleId());
        alertLog.setRuleName(rule.getRemark());
        alertLog.setTriggerValue(value.toString());
        alertLog.setLevel(rule.getLevel());
        alertLog.setAlertTime(new Date());
        alertLog.setConfirmStatus(0); // 未确认
        
        // 生成告警消息
        String message = rule.getMessageTemplate();
        if (StringUtils.isNotEmpty(message)) {
            message = message.replace("${deviceName}", device.getDeviceName())
                            .replace("${value}", value.toString())
                            .replace("${threshold}", rule.getThreshold());
        } else {
            message = "设备 " + device.getDeviceName() + " 的 " + rule.getIdentifier() + " 属性触发告警，当前值：" + value;
        }
        alertLog.setAlertMessage(message);
        
        alertLogMapper.insertAlertLog(alertLog);
        log.info("生成告警记录：{}", alertLog.getAlertId());
    }

    /**
     * 获取设备级别的告警规则
     */
    private List<AlertRule> getDeviceRules(Long deviceId) {
        // 先从缓存获取
        List<AlertRule> rules = deviceRuleCache.get(deviceId);
        if (rules != null) {
            return rules;
        }
        
        // 从数据库查询
        rules = alertRuleMapper.selectEnabledAlertRules(deviceId, null);
        deviceRuleCache.put(deviceId, rules);
        return rules;
    }

    /**
     * 获取产品级别的告警规则
     */
    private List<AlertRule> getProductRules(Long productId) {
        // 先从缓存获取
        List<AlertRule> rules = productRuleCache.get(productId);
        if (rules != null) {
            return rules;
        }
        
        // 从数据库查询
        rules = alertRuleMapper.selectEnabledAlertRules(null, productId);
        productRuleCache.put(productId, rules);
        return rules;
    }

    /**
     * 刷新告警规则缓存
     */
    @Override
    public void refreshRuleCache() {
        deviceRuleCache.clear();
        productRuleCache.clear();
        init();
    }

    /**
     * 查询告警记录列表
     */
    @Override
    public List<AlertLog> selectAlertLogList(AlertLog alertLog) {
        return alertLogMapper.selectAlertLogList(alertLog);
    }

    /**
     * 确认告警
     */
    @Override
    @Transactional
    public int confirmAlertLog(Long alertId, String confirmUser) {
        return alertLogMapper.confirmAlertLog(alertId, confirmUser, new Date());
    }

    /**
     * 批量确认告警
     */
    @Override
    @Transactional
    public int batchConfirmAlertLogs(Long[] alertIds, String confirmUser) {
        return alertLogMapper.batchConfirmAlertLogs(alertIds, confirmUser, new Date());
    }
}
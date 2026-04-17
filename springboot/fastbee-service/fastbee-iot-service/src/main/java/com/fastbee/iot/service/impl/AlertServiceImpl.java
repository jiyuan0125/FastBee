package com.fastbee.iot.service.impl;

import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.domain.AlertRule;
import com.fastbee.iot.service.IAlertLogService;
import com.fastbee.iot.service.IAlertRuleService;
import com.fastbee.iot.service.IAlertService;
import com.fastbee.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 告警服务实现
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Service
public class AlertServiceImpl implements IAlertService
{
    @Autowired
    private IAlertRuleService alertRuleService;

    @Autowired
    private IAlertLogService alertLogService;

    /**
     * 检测设备告警
     * 
     * @param deviceId 设备ID
     * @param deviceNum 设备编号
     * @param productId 产品ID
     * @param propertyId 物模型属性标识符
     * @param value 上报值
     * @return 告警记录集合
     */
    @Override
    public List<AlertLog> detectAlert(Long deviceId, String deviceNum, Long productId, String propertyId, String value)
    {
        List<AlertLog> alertLogs = new ArrayList<>();

        // 查询启用的告警规则
        List<AlertRule> rules = alertRuleService.selectEnabledAlertRules(deviceId, productId);

        for (AlertRule rule : rules) {
            // 检查属性标识符是否匹配
            if (rule.getPropertyId().equals(propertyId)) {
                // 检查是否触发告警
                if (isTriggered(rule, value)) {
                    // 创建告警记录
                    AlertLog alertLog = createAlertLog(deviceId, deviceNum, productId, rule, value);
                    alertLogService.insertAlertLog(alertLog);
                    alertLogs.add(alertLog);
                }
            }
        }

        return alertLogs;
    }

    /**
     * 处理设备上报数据的告警检测
     * 
     * @param deviceId 设备ID
     * @param deviceNum 设备编号
     * @param productId 产品ID
     * @param propertyData 属性数据，格式为 {"propertyId": "value"}
     * @return 告警记录集合
     */
    @Override
    public List<AlertLog> processDeviceData(Long deviceId, String deviceNum, Long productId, Map<String, String> propertyData)
    {
        List<AlertLog> alertLogs = new ArrayList<>();

        for (Map.Entry<String, String> entry : propertyData.entrySet()) {
            String propertyId = entry.getKey();
            String value = entry.getValue();
            alertLogs.addAll(detectAlert(deviceId, deviceNum, productId, propertyId, value));
        }

        return alertLogs;
    }

    /**
     * 检查是否触发告警
     * 
     * @param rule 告警规则
     * @param value 上报值
     * @return 是否触发
     */
    private boolean isTriggered(AlertRule rule, String value)
    {
        try {
            double doubleValue = Double.parseDouble(value);
            double threshold1 = Double.parseDouble(rule.getThreshold1());

            switch (rule.getOperator()) {
                case ">":
                    return doubleValue > threshold1;
                case "<":
                    return doubleValue < threshold1;
                case "=":
                    return doubleValue == threshold1;
                case "between":
                    double threshold2 = Double.parseDouble(rule.getThreshold2());
                    return doubleValue >= threshold1 && doubleValue <= threshold2;
                default:
                    return false;
            }
        } catch (NumberFormatException e) {
            // 非数值类型的比较
            if ("=".equals(rule.getOperator())) {
                return value.equals(rule.getThreshold1());
            }
            return false;
        }
    }

    /**
     * 创建告警记录
     * 
     * @param deviceId 设备ID
     * @param deviceNum 设备编号
     * @param productId 产品ID
     * @param rule 告警规则
     * @param value 上报值
     * @return 告警记录
     */
    private AlertLog createAlertLog(Long deviceId, String deviceNum, Long productId, AlertRule rule, String value)
    {
        AlertLog alertLog = new AlertLog();
        alertLog.setDeviceId(deviceId);
        alertLog.setDeviceNum(deviceNum);
        alertLog.setRuleId(rule.getRuleId());
        alertLog.setTriggerValue(value);
        alertLog.setLevel(rule.getLevel());
        alertLog.setAlertTime(DateUtils.getNowDate());
        alertLog.setConfirmStatus(0); // 未确认

        // 生成告警消息
        String message = rule.getMessageTemplate();
        if (message == null || message.isEmpty()) {
            message = "设备 {deviceNum} 的 {propertyId} 属性值 {value} 触发告警";
        }
        message = message.replace("{deviceNum}", deviceNum)
                .replace("{propertyId}", rule.getPropertyId())
                .replace("{value}", value);
        alertLog.setAlertMessage(message);

        return alertLog;
    }
}

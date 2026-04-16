package com.fastbee.iot.service.impl;

import com.fastbee.iot.domain.AlertRule;
import com.fastbee.iot.mapper.AlertRuleMapper;
import com.fastbee.iot.service.IAlertRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 告警规则Service实现
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Service
public class AlertRuleServiceImpl implements IAlertRuleService
{
    @Autowired
    private AlertRuleMapper alertRuleMapper;

    @Autowired
    private AlertRuleCache alertRuleCache;

    /**
     * 查询告警规则
     * 
     * @param ruleId 告警规则主键
     * @return 告警规则
     */
    @Override
    public AlertRule selectAlertRuleByRuleId(Long ruleId)
    {
        return alertRuleMapper.selectAlertRuleByRuleId(ruleId);
    }

    /**
     * 查询告警规则列表
     * 
     * @param alertRule 告警规则
     * @return 告警规则集合
     */
    @Override
    public List<AlertRule> selectAlertRuleList(AlertRule alertRule)
    {
        return alertRuleMapper.selectAlertRuleList(alertRule);
    }

    /**
     * 按设备和产品查询启用的告警规则
     * 
     * @param deviceId 设备ID
     * @param productId 产品ID
     * @return 告警规则集合
     */
    @Override
    public List<AlertRule> selectEnabledAlertRules(Long deviceId, Long productId)
    {
        return alertRuleCache.getEnabledAlertRules(deviceId, productId);
    }

    /**
     * 新增告警规则
     * 
     * @param alertRule 告警规则
     * @return 结果
     */
    @Override
    public int insertAlertRule(AlertRule alertRule)
    {
        int result = alertRuleMapper.insertAlertRule(alertRule);
        // 清除缓存
        alertRuleCache.clearCache(alertRule.getDeviceId(), alertRule.getProductId());
        return result;
    }

    /**
     * 修改告警规则
     * 
     * @param alertRule 告警规则
     * @return 结果
     */
    @Override
    public int updateAlertRule(AlertRule alertRule)
    {
        int result = alertRuleMapper.updateAlertRule(alertRule);
        // 清除缓存
        alertRuleCache.clearCache(alertRule.getDeviceId(), alertRule.getProductId());
        return result;
    }

    /**
     * 删除告警规则
     * 
     * @param ruleId 告警规则主键
     * @return 结果
     */
    @Override
    public int deleteAlertRuleByRuleId(Long ruleId)
    {
        AlertRule rule = alertRuleMapper.selectAlertRuleByRuleId(ruleId);
        int result = alertRuleMapper.deleteAlertRuleByRuleId(ruleId);
        // 清除缓存
        if (rule != null) {
            alertRuleCache.clearCache(rule.getDeviceId(), rule.getProductId());
        }
        return result;
    }

    /**
     * 批量删除告警规则
     * 
     * @param ruleIds 需要删除的数据主键集合
     * @return 结果
     */
    @Override
    public int deleteAlertRuleByRuleIds(Long[] ruleIds)
    {
        // 先查询规则信息，用于清除缓存
        for (Long ruleId : ruleIds) {
            AlertRule rule = alertRuleMapper.selectAlertRuleByRuleId(ruleId);
            if (rule != null) {
                alertRuleCache.clearCache(rule.getDeviceId(), rule.getProductId());
            }
        }
        return alertRuleMapper.deleteAlertRuleByRuleIds(ruleIds);
    }
}

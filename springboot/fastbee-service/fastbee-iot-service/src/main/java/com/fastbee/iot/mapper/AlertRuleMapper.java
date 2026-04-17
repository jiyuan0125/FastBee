package com.fastbee.iot.mapper;

import com.fastbee.iot.domain.AlertRule;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 告警规则Mapper接口
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
public interface AlertRuleMapper 
{
    /**
     * 查询告警规则
     * 
     * @param ruleId 告警规则主键
     * @return 告警规则
     */
    public AlertRule selectAlertRuleByRuleId(Long ruleId);

    /**
     * 查询告警规则列表
     * 
     * @param alertRule 告警规则
     * @return 告警规则集合
     */
    public List<AlertRule> selectAlertRuleList(AlertRule alertRule);

    /**
     * 按设备和产品查询启用的告警规则
     * 
     * @param deviceId 设备ID
     * @param productId 产品ID
     * @return 告警规则集合
     */
    public List<AlertRule> selectEnabledAlertRules(@Param("deviceId") Long deviceId, @Param("productId") Long productId);

    /**
     * 新增告警规则
     * 
     * @param alertRule 告警规则
     * @return 结果
     */
    public int insertAlertRule(AlertRule alertRule);

    /**
     * 修改告警规则
     * 
     * @param alertRule 告警规则
     * @return 结果
     */
    public int updateAlertRule(AlertRule alertRule);

    /**
     * 删除告警规则
     * 
     * @param ruleId 告警规则主键
     * @return 结果
     */
    public int deleteAlertRuleByRuleId(Long ruleId);

    /**
     * 批量删除告警规则
     * 
     * @param ruleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAlertRuleByRuleIds(Long[] ruleIds);
}

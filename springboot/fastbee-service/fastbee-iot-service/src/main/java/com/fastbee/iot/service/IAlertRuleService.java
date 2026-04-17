package com.fastbee.iot.service;

import com.fastbee.iot.domain.AlertRule;

import java.util.List;

/**
 * 告警规则服务接口
 *
 * @author system
 * @date 2026-04-17
 */
public interface IAlertRuleService {

    /**
     * 查询告警规则
     *
     * @param ruleId 告警规则ID
     * @return 告警规则
     */
    public AlertRule selectAlertRuleById(Long ruleId);

    /**
     * 查询告警规则列表
     *
     * @param alertRule 告警规则
     * @return 告警规则集合
     */
    public List<AlertRule> selectAlertRuleList(AlertRule alertRule);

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
     * @param ruleId 告警规则ID
     * @return 结果
     */
    public int deleteAlertRuleById(Long ruleId);

    /**
     * 批量删除告警规则
     *
     * @param ruleIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteAlertRuleByIds(Long[] ruleIds);
}
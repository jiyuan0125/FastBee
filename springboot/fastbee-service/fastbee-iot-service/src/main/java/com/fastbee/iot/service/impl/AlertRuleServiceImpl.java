package com.fastbee.iot.service.impl;

import com.fastbee.common.utils.DateUtils;
import com.fastbee.iot.domain.AlertRule;
import com.fastbee.iot.mapper.AlertRuleMapper;
import com.fastbee.iot.service.IAlertRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.fastbee.common.utils.SecurityUtils.getUsername;

/**
 * 告警规则服务实现类
 *
 * @author system
 * @date 2026-04-17
 */
@Service
public class AlertRuleServiceImpl implements IAlertRuleService {

    @Autowired
    private AlertRuleMapper alertRuleMapper;

    /**
     * 查询告警规则
     *
     * @param ruleId 告警规则ID
     * @return 告警规则
     */
    @Override
    public AlertRule selectAlertRuleById(Long ruleId) {
        return alertRuleMapper.selectAlertRuleById(ruleId);
    }

    /**
     * 查询告警规则列表
     *
     * @param alertRule 告警规则
     * @return 告警规则集合
     */
    @Override
    public List<AlertRule> selectAlertRuleList(AlertRule alertRule) {
        return alertRuleMapper.selectAlertRuleList(alertRule);
    }

    /**
     * 新增告警规则
     *
     * @param alertRule 告警规则
     * @return 结果
     */
    @Override
    @Transactional
    public int insertAlertRule(AlertRule alertRule) {
        alertRule.setCreateBy(getUsername());
        alertRule.setCreateTime(DateUtils.getNowDate());
        alertRule.setDelFlag("0");
        return alertRuleMapper.insertAlertRule(alertRule);
    }

    /**
     * 修改告警规则
     *
     * @param alertRule 告警规则
     * @return 结果
     */
    @Override
    @Transactional
    public int updateAlertRule(AlertRule alertRule) {
        alertRule.setUpdateBy(getUsername());
        alertRule.setUpdateTime(DateUtils.getNowDate());
        return alertRuleMapper.updateAlertRule(alertRule);
    }

    /**
     * 删除告警规则
     *
     * @param ruleId 告警规则ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteAlertRuleById(Long ruleId) {
        return alertRuleMapper.deleteAlertRuleById(ruleId);
    }

    /**
     * 批量删除告警规则
     *
     * @param ruleIds 需要删除的数据ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteAlertRuleByIds(Long[] ruleIds) {
        return alertRuleMapper.deleteAlertRuleByIds(ruleIds);
    }
}
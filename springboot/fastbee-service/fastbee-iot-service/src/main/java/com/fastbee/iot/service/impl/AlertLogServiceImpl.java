package com.fastbee.iot.service.impl;

import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.mapper.AlertLogMapper;
import com.fastbee.iot.service.IAlertLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 告警记录Service实现
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Service
public class AlertLogServiceImpl implements IAlertLogService
{
    @Autowired
    private AlertLogMapper alertLogMapper;

    /**
     * 查询告警记录
     * 
     * @param alertId 告警记录主键
     * @return 告警记录
     */
    @Override
    public AlertLog selectAlertLogByAlertId(Long alertId)
    {
        return alertLogMapper.selectAlertLogByAlertId(alertId);
    }

    /**
     * 查询告警记录列表
     * 
     * @param alertLog 告警记录
     * @return 告警记录集合
     */
    @Override
    public List<AlertLog> selectAlertLogList(AlertLog alertLog)
    {
        return alertLogMapper.selectAlertLogList(alertLog);
    }

    /**
     * 按设备、级别、时间范围查询告警记录
     * 
     * @param deviceId 设备ID
     * @param level 告警级别
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 告警记录集合
     */
    @Override
    public List<AlertLog> selectAlertLogsByCondition(
        Long deviceId,
        String level,
        Date startTime,
        Date endTime,
        Integer pageNum,
        Integer pageSize
    )
    {
        return alertLogMapper.selectAlertLogsByCondition(deviceId, level, startTime, endTime, pageNum, pageSize);
    }

    /**
     * 新增告警记录
     * 
     * @param alertLog 告警记录
     * @return 结果
     */
    @Override
    public int insertAlertLog(AlertLog alertLog)
    {
        return alertLogMapper.insertAlertLog(alertLog);
    }

    /**
     * 修改告警记录
     * 
     * @param alertLog 告警记录
     * @return 结果
     */
    @Override
    public int updateAlertLog(AlertLog alertLog)
    {
        return alertLogMapper.updateAlertLog(alertLog);
    }

    /**
     * 确认告警
     * 
     * @param alertId 告警记录主键
     * @param confirmBy 确认人
     * @return 结果
     */
    @Override
    public int confirmAlertLog(Long alertId, String confirmBy)
    {
        return alertLogMapper.confirmAlertLog(alertId, confirmBy, new Date());
    }

    /**
     * 批量确认告警
     * 
     * @param alertIds 需要确认的告警记录主键集合
     * @param confirmBy 确认人
     * @return 结果
     */
    @Override
    public int batchConfirmAlertLog(Long[] alertIds, String confirmBy)
    {
        return alertLogMapper.batchConfirmAlertLog(alertIds, confirmBy, new Date());
    }

    /**
     * 删除告警记录
     * 
     * @param alertId 告警记录主键
     * @return 结果
     */
    @Override
    public int deleteAlertLogByAlertId(Long alertId)
    {
        return alertLogMapper.deleteAlertLogByAlertId(alertId);
    }

    /**
     * 批量删除告警记录
     * 
     * @param alertIds 需要删除的数据主键集合
     * @return 结果
     */
    @Override
    public int deleteAlertLogByAlertIds(Long[] alertIds)
    {
        return alertLogMapper.deleteAlertLogByAlertIds(alertIds);
    }
}

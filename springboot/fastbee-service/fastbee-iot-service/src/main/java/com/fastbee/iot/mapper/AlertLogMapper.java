package com.fastbee.iot.mapper;

import com.fastbee.iot.domain.AlertLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

/**
 * 告警记录Mapper接口
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
public interface AlertLogMapper 
{
    /**
     * 查询告警记录
     * 
     * @param alertId 告警记录主键
     * @return 告警记录
     */
    public AlertLog selectAlertLogByAlertId(Long alertId);

    /**
     * 查询告警记录列表
     * 
     * @param alertLog 告警记录
     * @return 告警记录集合
     */
    public List<AlertLog> selectAlertLogList(AlertLog alertLog);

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
    public List<AlertLog> selectAlertLogsByCondition(
        @Param("deviceId") Long deviceId,
        @Param("level") String level,
        @Param("startTime") Date startTime,
        @Param("endTime") Date endTime,
        @Param("pageNum") Integer pageNum,
        @Param("pageSize") Integer pageSize
    );

    /**
     * 新增告警记录
     * 
     * @param alertLog 告警记录
     * @return 结果
     */
    public int insertAlertLog(AlertLog alertLog);

    /**
     * 修改告警记录
     * 
     * @param alertLog 告警记录
     * @return 结果
     */
    public int updateAlertLog(AlertLog alertLog);

    /**
     * 确认告警
     * 
     * @param alertId 告警记录主键
     * @param confirmBy 确认人
     * @param confirmTime 确认时间
     * @return 结果
     */
    public int confirmAlertLog(@Param("alertId") Long alertId, @Param("confirmBy") String confirmBy, @Param("confirmTime") Date confirmTime);

    /**
     * 批量确认告警
     * 
     * @param alertIds 需要确认的告警记录主键集合
     * @param confirmBy 确认人
     * @param confirmTime 确认时间
     * @return 结果
     */
    public int batchConfirmAlertLog(@Param("alertIds") Long[] alertIds, @Param("confirmBy") String confirmBy, @Param("confirmTime") Date confirmTime);

    /**
     * 删除告警记录
     * 
     * @param alertId 告警记录主键
     * @return 结果
     */
    public int deleteAlertLogByAlertId(Long alertId);

    /**
     * 批量删除告警记录
     * 
     * @param alertIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAlertLogByAlertIds(Long[] alertIds);
}

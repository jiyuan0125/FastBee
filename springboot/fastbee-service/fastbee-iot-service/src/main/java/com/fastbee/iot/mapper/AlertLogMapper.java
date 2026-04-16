package com.fastbee.iot.mapper;

import com.fastbee.iot.domain.AlertLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

/**
 * 告警记录Mapper接口
 *
 * @author system
 * @date 2026-04-16
 */
@Mapper
public interface AlertLogMapper
{
    /**
     * 查询告警记录
     *
     * @param alertId 告警记录ID
     * @return 告警记录
     */
    public AlertLog selectAlertLogById(Long alertId);

    /**
     * 查询告警记录列表
     *
     * @param alertLog 告警记录
     * @return 告警记录集合
     */
    public List<AlertLog> selectAlertLogList(AlertLog alertLog);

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
     * 删除告警记录
     *
     * @param alertId 告警记录ID
     * @return 结果
     */
    public int deleteAlertLogById(Long alertId);

    /**
     * 批量删除告警记录
     *
     * @param alertIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteAlertLogByIds(Long[] alertIds);

    /**
     * 按设备、级别、时间范围查询告警记录
     *
     * @param deviceId 设备ID
     * @param level 告警级别
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 告警记录集合
     */
    public List<AlertLog> selectAlertLogsByCondition(@Param("deviceId") Long deviceId, 
                                                    @Param("level") String level, 
                                                    @Param("startTime") Date startTime, 
                                                    @Param("endTime") Date endTime, 
                                                    @Param("pageNum") Integer pageNum, 
                                                    @Param("pageSize") Integer pageSize);

    /**
     * 确认告警
     *
     * @param alertId 告警ID
     * @param confirmUser 确认人
     * @param confirmTime 确认时间
     * @return 结果
     */
    public int confirmAlertLog(@Param("alertId") Long alertId, 
                              @Param("confirmUser") String confirmUser, 
                              @Param("confirmTime") Date confirmTime);

    /**
     * 批量确认告警
     *
     * @param alertIds 告警ID数组
     * @param confirmUser 确认人
     * @param confirmTime 确认时间
     * @return 结果
     */
    public int batchConfirmAlertLogs(@Param("alertIds") Long[] alertIds, 
                                     @Param("confirmUser") String confirmUser, 
                                     @Param("confirmTime") Date confirmTime);
}
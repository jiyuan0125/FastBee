package com.fastbee.iot.service;

import com.alibaba.fastjson2.JSONObject;
import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.domain.AlertRule;

import java.util.List;

/**
 * 告警服务接口
 *
 * @author system
 * @date 2026-04-16
 */
public interface IAlertService {

    /**
     * 处理设备上报数据，检测告警
     *
     * @param deviceId 设备ID
     * @param productId 产品ID
     * @param thingsModelData 物模型数据
     */
    void processDeviceData(Long deviceId, Long productId, JSONObject thingsModelData);

    /**
     * 刷新告警规则缓存
     */
    void refreshRuleCache();

    /**
     * 查询告警记录列表
     *
     * @param alertLog 告警记录
     * @return 告警记录集合
     */
    List<AlertLog> selectAlertLogList(AlertLog alertLog);

    /**
     * 确认告警
     *
     * @param alertId 告警ID
     * @param confirmUser 确认人
     * @return 结果
     */
    int confirmAlertLog(Long alertId, String confirmUser);

    /**
     * 批量确认告警
     *
     * @param alertIds 告警ID数组
     * @param confirmUser 确认人
     * @return 结果
     */
    int batchConfirmAlertLogs(Long[] alertIds, String confirmUser);
}
package com.fastbee.iot.service;

import com.fastbee.iot.domain.AlertLog;

import java.util.List;

/**
 * 告警服务接口
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
public interface IAlertService 
{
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
    public List<AlertLog> detectAlert(Long deviceId, String deviceNum, Long productId, String propertyId, String value);

    /**
     * 处理设备上报数据的告警检测
     * 
     * @param deviceId 设备ID
     * @param deviceNum 设备编号
     * @param productId 产品ID
     * @param propertyData 属性数据，格式为 {"propertyId": "value"}
     * @return 告警记录集合
     */
    public List<AlertLog> processDeviceData(Long deviceId, String deviceNum, Long productId, java.util.Map<String, String> propertyData);
}

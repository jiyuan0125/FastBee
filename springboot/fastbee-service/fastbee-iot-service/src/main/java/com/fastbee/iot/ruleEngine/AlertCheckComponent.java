package com.fastbee.iot.ruleEngine;

import com.fastbee.iot.service.IAlertService;
import com.yomahub.liteflow.core.NodeComponent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 告警检测组件
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Component("alertCheck")
public class AlertCheckComponent extends NodeComponent {

    @Autowired
    private IAlertService alertService;

    @Override
    public void process() throws Exception {
        // 获取上下文数据
        Map<String, Object> data = this.getRequestData();
        Long deviceId = (Long) data.get("deviceId");
        String deviceNum = (String) data.get("deviceNum");
        Long productId = (Long) data.get("productId");
        Map<String, String> propertyData = (Map<String, String>) data.get("propertyData");

        // 处理告警检测
        alertService.processDeviceData(deviceId, deviceNum, productId, propertyData);
    }
}

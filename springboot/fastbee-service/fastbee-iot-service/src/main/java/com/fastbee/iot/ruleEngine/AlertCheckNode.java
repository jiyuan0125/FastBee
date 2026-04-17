package com.fastbee.iot.ruleEngine;

import com.alibaba.fastjson2.JSONObject;
import com.fastbee.iot.service.IAlertService;
import com.yomahub.liteflow.core.NodeComponent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 告警检测节点组件
 *
 * @author system
 * @date 2026-04-17
 */
@Component("alertCheckNode")
public class AlertCheckNode extends NodeComponent {

    private static final Logger log = LoggerFactory.getLogger(AlertCheckNode.class);

    @Autowired
    private IAlertService alertService;

    @Override
    public void process() {
        try {
            // 获取上下文参数
            JSONObject context = this.getFirstContextBean();
            if (context == null) {
                log.error("告警检测节点上下文为空");
                return;
            }

            Long deviceId = context.getLong("deviceId");
            Long productId = context.getLong("productId");
            JSONObject thingsModelData = context.getJSONObject("thingsModelData");

            if (deviceId == null || productId == null || thingsModelData == null) {
                log.error("告警检测节点参数不完整");
                return;
            }

            // 执行告警检测
            alertService.processDeviceData(deviceId, productId, thingsModelData);
            log.info("告警检测节点执行完成");
        } catch (Exception e) {
            log.error("告警检测节点执行异常", e);
        }
    }
}
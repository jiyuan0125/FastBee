package com.fastbee.iot.ruleEngine;

import com.yomahub.liteflow.builder.el.LiteFlowChainELBuilder;
import com.yomahub.liteflow.flow.FlowBus;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * 告警检测规则链
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Component
public class AlertCheckChain {

    @PostConstruct
    public void init() {
        // 构建告警检测规则链
        LiteFlowChainELBuilder.createChain()
                .setChainName("alertCheckChain")
                .setEL("alertCheck")
                .build();
    }
}

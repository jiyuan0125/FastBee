package com.fastbee.iot.service.impl;

import com.fastbee.common.core.redis.RedisCache;
import com.fastbee.common.core.redis.RedisKeyBuilder;
import com.fastbee.iot.domain.AlertRule;
import com.fastbee.iot.mapper.AlertRuleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * 告警规则缓存
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Component
public class AlertRuleCache {

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private AlertRuleMapper alertRuleMapper;

    // 本地缓存，提高性能
    private final Map<String, List<AlertRule>> localCache = new ConcurrentHashMap<>();

    /**
     * 获取设备和产品的启用告警规则
     * 
     * @param deviceId 设备ID
     * @param productId 产品ID
     * @return 告警规则列表
     */
    public List<AlertRule> getEnabledAlertRules(Long deviceId, Long productId) {
        String cacheKey = buildCacheKey(deviceId, productId);

        // 先从本地缓存获取
        List<AlertRule> rules = localCache.get(cacheKey);
        if (rules != null) {
            return rules;
        }

        // 从Redis缓存获取
        rules = redisCache.getCacheObject(cacheKey);
        if (rules != null) {
            localCache.put(cacheKey, rules);
            return rules;
        }

        // 从数据库查询
        rules = alertRuleMapper.selectEnabledAlertRules(deviceId, productId);

        // 缓存到Redis和本地缓存
        redisCache.setCacheObject(cacheKey, rules, 3600, TimeUnit.SECONDS); // 缓存1小时
        localCache.put(cacheKey, rules);

        return rules;
    }

    /**
     * 清除缓存
     * 
     * @param deviceId 设备ID
     * @param productId 产品ID
     */
    public void clearCache(Long deviceId, Long productId) {
        String cacheKey = buildCacheKey(deviceId, productId);
        redisCache.deleteObject(cacheKey);
        localCache.remove(cacheKey);

        // 清除产品维度的缓存
        if (deviceId != null) {
            String productCacheKey = buildCacheKey(null, productId);
            redisCache.deleteObject(productCacheKey);
            localCache.remove(productCacheKey);
        }
    }

    /**
     * 构建缓存键
     * 
     * @param deviceId 设备ID
     * @param productId 产品ID
     * @return 缓存键
     */
    private String buildCacheKey(Long deviceId, Long productId) {
        if (deviceId != null) {
            return RedisKeyBuilder.buildAlertRuleCacheKey(deviceId, productId);
        } else {
            return RedisKeyBuilder.buildAlertRuleCacheKey(productId);
        }
    }
}

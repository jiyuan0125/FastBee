package com.fastbee.iot.controller;

import com.fastbee.common.core.domain.AjaxResult;
import com.fastbee.common.core.page.TableDataInfo;
import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.service.IAlertService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

import static com.fastbee.common.utils.SecurityUtils.getUsername;

/**
 * 告警控制器
 *
 * @author system
 * @date 2026-04-16
 */
@Api(value = "告警管理", tags = {"告警管理"})
@RestController
@RequestMapping("/iot/alert")
public class AlertController {

    @Autowired
    private IAlertService alertService;

    /**
     * 查询告警记录列表
     */
    @ApiOperation("查询告警记录列表")
    @GetMapping("/list")
    public TableDataInfo list(AlertLog alertLog, 
                              @RequestParam(required = false) Date startTime, 
                              @RequestParam(required = false) Date endTime) {
        // 这里可以实现分页查询逻辑
        // 暂时返回所有记录
        return TableDataInfo.build(alertService.selectAlertLogList(alertLog));
    }

    /**
     * 确认告警
     */
    @ApiOperation("确认告警")
    @PutMapping("/confirm/{alertId}")
    public AjaxResult confirm(@PathVariable Long alertId) {
        String username = getUsername();
        int result = alertService.confirmAlertLog(alertId, username);
        return result > 0 ? AjaxResult.success() : AjaxResult.error("确认失败");
    }

    /**
     * 批量确认告警
     */
    @ApiOperation("批量确认告警")
    @PutMapping("/batchConfirm")
    public AjaxResult batchConfirm(@RequestBody Long[] alertIds) {
        String username = getUsername();
        int result = alertService.batchConfirmAlertLogs(alertIds, username);
        return result > 0 ? AjaxResult.success() : AjaxResult.error("批量确认失败");
    }

    /**
     * 刷新告警规则缓存
     */
    @ApiOperation("刷新告警规则缓存")
    @PostMapping("/refreshCache")
    public AjaxResult refreshCache() {
        alertService.refreshRuleCache();
        return AjaxResult.success("缓存刷新成功");
    }
}
package com.fastbee.data.controller;

import com.fastbee.common.annotation.Log;
import com.fastbee.common.core.controller.BaseController;
import com.fastbee.common.core.domain.AjaxResult;
import com.fastbee.common.core.page.TableDataInfo;
import com.fastbee.common.enums.BusinessType;
import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.service.IAlertService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

/**
 * 告警控制器
 *
 * @author system
 * @date 2026-04-16
 */
@Api(tags = "告警管理")
@RestController
@RequestMapping("/iot/alert")
public class AlertController extends BaseController {

    @Autowired
    private IAlertService alertService;

    /**
     * 查询告警记录列表
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:list')")
    @GetMapping("/list")
    @ApiOperation("查询告警记录列表")
    public TableDataInfo list(AlertLog alertLog, 
                              @RequestParam(required = false) Date startTime, 
                              @RequestParam(required = false) Date endTime) {
        startPage();
        return getDataTable(alertService.selectAlertLogList(alertLog));
    }

    /**
     * 确认告警
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:confirm')")
    @Log(title = "确认告警", businessType = BusinessType.UPDATE)
    @PutMapping("/confirm/{alertId}")
    @ApiOperation("确认告警")
    public AjaxResult confirm(@PathVariable Long alertId) {
        return toAjax(alertService.confirmAlertLog(alertId, getUsername()));
    }

    /**
     * 批量确认告警
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:confirm')")
    @Log(title = "批量确认告警", businessType = BusinessType.UPDATE)
    @PutMapping("/batchConfirm")
    @ApiOperation("批量确认告警")
    public AjaxResult batchConfirm(@RequestBody Long[] alertIds) {
        return toAjax(alertService.batchConfirmAlertLogs(alertIds, getUsername()));
    }

    /**
     * 刷新告警规则缓存
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:refresh')")
    @PostMapping("/refreshCache")
    @ApiOperation("刷新告警规则缓存")
    public AjaxResult refreshCache() {
        alertService.refreshRuleCache();
        return AjaxResult.success("缓存刷新成功");
    }
}
package com.fastbee.data.controller;

import com.fastbee.common.annotation.Log;
import com.fastbee.common.core.controller.BaseController;
import com.fastbee.common.core.domain.AjaxResult;
import com.fastbee.common.core.page.TableDataInfo;
import com.fastbee.common.core.page.TableSupport;
import com.fastbee.common.enums.BusinessType;
import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.service.IAlertLogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Date;

/**
 * 告警记录Controller
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Api(tags = "告警记录管理")
@RestController
@RequestMapping("/iot/alert/log")
public class AlertLogController extends BaseController
{
    @Autowired
    private IAlertLogService alertLogService;

    /**
     * 查询告警记录列表
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:log:list')")
    @GetMapping("/list")
    @ApiOperation("告警记录分页列表")
    public TableDataInfo list(AlertLog alertLog)
    {
        startPage();
        return getDataTable(alertLogService.selectAlertLogList(alertLog));
    }

    /**
     * 按设备、级别、时间范围查询告警记录
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:log:list')")
    @GetMapping("/listByCondition")
    @ApiOperation("按条件查询告警记录")
    public TableDataInfo listByCondition(
        Long deviceId,
        String level,
        Date startTime,
        Date endTime
    )
    {
        startPage();
        return getDataTable(alertLogService.selectAlertLogsByCondition(
            deviceId,
            level,
            startTime,
            endTime,
            TableSupport.getPageDomain().getPageNum(),
            TableSupport.getPageDomain().getPageSize()
        ));
    }

    /**
     * 获取告警记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:log:query')")
    @GetMapping(value = "/{alertId}")
    @ApiOperation("获取告警记录详情")
    public AjaxResult getInfo(@PathVariable("alertId") Long alertId)
    {
        return AjaxResult.success(alertLogService.selectAlertLogByAlertId(alertId));
    }

    /**
     * 确认告警
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:log:confirm')")
    @Log(title = "确认告警", businessType = BusinessType.UPDATE)
    @PutMapping("/confirm/{alertId}")
    @ApiOperation("确认告警")
    public AjaxResult confirm(@PathVariable("alertId") Long alertId)
    {
        return toAjax(alertLogService.confirmAlertLog(alertId, getUsername()));
    }

    /**
     * 批量确认告警
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:log:confirm')")
    @Log(title = "批量确认告警", businessType = BusinessType.UPDATE)
    @PutMapping("/batchConfirm")
    @ApiOperation("批量确认告警")
    public AjaxResult batchConfirm(@RequestBody Long[] alertIds)
    {
        return toAjax(alertLogService.batchConfirmAlertLog(alertIds, getUsername()));
    }

    /**
     * 删除告警记录
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:log:remove')")
    @Log(title = "删除告警记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{alertIds}")
    @ApiOperation("批量删除告警记录")
    public AjaxResult remove(@PathVariable Long[] alertIds)
    {
        return toAjax(alertLogService.deleteAlertLogByAlertIds(alertIds));
    }
}

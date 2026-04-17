package com.fastbee.data.controller;

import com.fastbee.common.annotation.Log;
import com.fastbee.common.core.controller.BaseController;
import com.fastbee.common.core.domain.AjaxResult;
import com.fastbee.common.core.page.TableDataInfo;
import com.fastbee.common.enums.BusinessType;
import com.fastbee.iot.domain.AlertRule;
import com.fastbee.iot.service.IAlertRuleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 告警规则控制器
 *
 * @author system
 * @date 2026-04-17
 */
@Api(tags = "告警规则管理")
@RestController
@RequestMapping("/iot/alertRule")
public class AlertRuleController extends BaseController {

    @Autowired
    private IAlertRuleService alertRuleService;

    /**
     * 查询告警规则列表
     */
    @PreAuthorize("@ss.hasPermi('iot:alertRule:list')")
    @GetMapping("/list")
    @ApiOperation("查询告警规则列表")
    public TableDataInfo list(AlertRule alertRule) {
        startPage();
        return getDataTable(alertRuleService.selectAlertRuleList(alertRule));
    }

    /**
     * 获取告警规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('iot:alertRule:query')")
    @GetMapping(value = "/{ruleId}")
    @ApiOperation("获取告警规则详情")
    public AjaxResult getInfo(@PathVariable("ruleId") Long ruleId) {
        return AjaxResult.success(alertRuleService.selectAlertRuleById(ruleId));
    }

    /**
     * 新增告警规则
     */
    @PreAuthorize("@ss.hasPermi('iot:alertRule:add')")
    @Log(title = "新增告警规则", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation("新增告警规则")
    public AjaxResult add(@RequestBody AlertRule alertRule) {
        return toAjax(alertRuleService.insertAlertRule(alertRule));
    }

    /**
     * 修改告警规则
     */
    @PreAuthorize("@ss.hasPermi('iot:alertRule:edit')")
    @Log(title = "修改告警规则", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation("修改告警规则")
    public AjaxResult edit(@RequestBody AlertRule alertRule) {
        return toAjax(alertRuleService.updateAlertRule(alertRule));
    }

    /**
     * 删除告警规则
     */
    @PreAuthorize("@ss.hasPermi('iot:alertRule:remove')")
    @Log(title = "删除告警规则", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ruleIds}")
    @ApiOperation("批量删除告警规则")
    public AjaxResult remove(@PathVariable Long[] ruleIds) {
        return toAjax(alertRuleService.deleteAlertRuleByIds(ruleIds));
    }
}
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

/**
 * 告警规则Controller
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
@Api(tags = "告警规则管理")
@RestController
@RequestMapping("/iot/alert/rule")
public class AlertRuleController extends BaseController
{
    @Autowired
    private IAlertRuleService alertRuleService;

    /**
     * 查询告警规则列表
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:rule:list')")
    @GetMapping("/list")
    @ApiOperation("告警规则分页列表")
    public TableDataInfo list(AlertRule alertRule)
    {
        startPage();
        return getDataTable(alertRuleService.selectAlertRuleList(alertRule));
    }

    /**
     * 获取告警规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:rule:query')")
    @GetMapping(value = "/{ruleId}")
    @ApiOperation("获取告警规则详情")
    public AjaxResult getInfo(@PathVariable("ruleId") Long ruleId)
    {
        return AjaxResult.success(alertRuleService.selectAlertRuleByRuleId(ruleId));
    }

    /**
     * 新增告警规则
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:rule:add')")
    @Log(title = "添加告警规则", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation("添加告警规则")
    public AjaxResult add(@RequestBody AlertRule alertRule)
    {
        return toAjax(alertRuleService.insertAlertRule(alertRule));
    }

    /**
     * 修改告警规则
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:rule:edit')")
    @Log(title = "修改告警规则", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation("修改告警规则")
    public AjaxResult edit(@RequestBody AlertRule alertRule)
    {
        return toAjax(alertRuleService.updateAlertRule(alertRule));
    }

    /**
     * 删除告警规则
     */
    @PreAuthorize("@ss.hasPermi('iot:alert:rule:remove')")
    @Log(title = "删除告警规则", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ruleIds}")
    @ApiOperation("批量删除告警规则")
    public AjaxResult remove(@PathVariable Long[] ruleIds)
    {
        return toAjax(alertRuleService.deleteAlertRuleByRuleIds(ruleIds));
    }
}

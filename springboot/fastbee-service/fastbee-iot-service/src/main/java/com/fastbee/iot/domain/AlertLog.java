package com.fastbee.iot.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fastbee.common.annotation.Excel;
import com.fastbee.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 告警记录对象 iot_alert_log
 *
 * @author system
 * @date 2026-04-16
 */
@ApiModel(value = "AlertLog", description = "告警记录对象 iot_alert_log")
public class AlertLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 告警ID */
    @ApiModelProperty("告警ID")
    private Long alertId;

    /** 设备ID */
    @ApiModelProperty("设备ID")
    @Excel(name = "设备ID")
    private Long deviceId;

    /** 设备名称 */
    @ApiModelProperty("设备名称")
    @Excel(name = "设备名称")
    private String deviceName;

    /** 规则ID */
    @ApiModelProperty("规则ID")
    @Excel(name = "规则ID")
    private Long ruleId;

    /** 规则名称 */
    @ApiModelProperty("规则名称")
    @Excel(name = "规则名称")
    private String ruleName;

    /** 触发值 */
    @ApiModelProperty("触发值")
    @Excel(name = "触发值")
    private String triggerValue;

    /** 告警级别（info/warning/critical） */
    @ApiModelProperty("告警级别（info/warning/critical）")
    @Excel(name = "告警级别")
    private String level;

    /** 告警时间 */
    @ApiModelProperty("告警时间")
    @Excel(name = "告警时间")
    private Date alertTime;

    /** 确认状态（0-未确认，1-已确认） */
    @ApiModelProperty("确认状态（0-未确认，1-已确认）")
    @Excel(name = "确认状态")
    private Integer confirmStatus;

    /** 确认人 */
    @ApiModelProperty("确认人")
    @Excel(name = "确认人")
    private String confirmUser;

    /** 确认时间 */
    @ApiModelProperty("确认时间")
    @Excel(name = "确认时间")
    private Date confirmTime;

    /** 告警消息 */
    @ApiModelProperty("告警消息")
    @Excel(name = "告警消息")
    private String alertMessage;

    /** 删除标志（0代表存在 2代表删除） */
    @ApiModelProperty("删除标志")
    private String delFlag;

    public void setAlertId(Long alertId)
    {
        this.alertId = alertId;
    }

    public Long getAlertId()
    {
        return alertId;
    }
    public void setDeviceId(Long deviceId)
    {
        this.deviceId = deviceId;
    }

    public Long getDeviceId()
    {
        return deviceId;
    }
    public void setDeviceName(String deviceName)
    {
        this.deviceName = deviceName;
    }

    public String getDeviceName()
    {
        return deviceName;
    }
    public void setRuleId(Long ruleId)
    {
        this.ruleId = ruleId;
    }

    public Long getRuleId()
    {
        return ruleId;
    }
    public void setRuleName(String ruleName)
    {
        this.ruleName = ruleName;
    }

    public String getRuleName()
    {
        return ruleName;
    }
    public void setTriggerValue(String triggerValue)
    {
        this.triggerValue = triggerValue;
    }

    public String getTriggerValue()
    {
        return triggerValue;
    }
    public void setLevel(String level)
    {
        this.level = level;
    }

    public String getLevel()
    {
        return level;
    }
    public void setAlertTime(Date alertTime)
    {
        this.alertTime = alertTime;
    }

    public Date getAlertTime()
    {
        return alertTime;
    }
    public void setConfirmStatus(Integer confirmStatus)
    {
        this.confirmStatus = confirmStatus;
    }

    public Integer getConfirmStatus()
    {
        return confirmStatus;
    }
    public void setConfirmUser(String confirmUser)
    {
        this.confirmUser = confirmUser;
    }

    public String getConfirmUser()
    {
        return confirmUser;
    }
    public void setConfirmTime(Date confirmTime)
    {
        this.confirmTime = confirmTime;
    }

    public Date getConfirmTime()
    {
        return confirmTime;
    }
    public void setAlertMessage(String alertMessage)
    {
        this.alertMessage = alertMessage;
    }

    public String getAlertMessage()
    {
        return alertMessage;
    }
    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("alertId", getAlertId())
            .append("deviceId", getDeviceId())
            .append("deviceName", getDeviceName())
            .append("ruleId", getRuleId())
            .append("ruleName", getRuleName())
            .append("triggerValue", getTriggerValue())
            .append("level", getLevel())
            .append("alertTime", getAlertTime())
            .append("confirmStatus", getConfirmStatus())
            .append("confirmUser", getConfirmUser())
            .append("confirmTime", getConfirmTime())
            .append("alertMessage", getAlertMessage())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
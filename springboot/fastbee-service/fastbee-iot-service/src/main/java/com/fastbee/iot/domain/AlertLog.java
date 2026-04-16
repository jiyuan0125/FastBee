package com.fastbee.iot.domain;

import com.fastbee.common.annotation.Excel;
import com.fastbee.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 告警记录对象 iot_alert_log
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
public class AlertLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 告警ID */
    private Long alertId;

    /** 设备ID */
    @Excel(name = "设备ID")
    private Long deviceId;

    /** 设备编号 */
    @Excel(name = "设备编号")
    private String deviceNum;

    /** 规则ID */
    @Excel(name = "规则ID")
    private Long ruleId;

    /** 触发值 */
    @Excel(name = "触发值")
    private String triggerValue;

    /** 告警级别（info/warning/critical） */
    @Excel(name = "告警级别")
    private String level;

    /** 告警时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "告警时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date alertTime;

    /** 确认状态（0=未确认，1=已确认） */
    @Excel(name = "确认状态", readConverterExp = "0=未确认，1=已确认")
    private Integer confirmStatus;

    /** 确认时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "确认时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date confirmTime;

    /** 确认人 */
    @Excel(name = "确认人")
    private String confirmBy;

    /** 告警消息 */
    @Excel(name = "告警消息")
    private String alertMessage;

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
    public void setDeviceNum(String deviceNum)
    {
        this.deviceNum = deviceNum;
    }

    public String getDeviceNum()
    {
        return deviceNum;
    }
    public void setRuleId(Long ruleId)
    {
        this.ruleId = ruleId;
    }

    public Long getRuleId()
    {
        return ruleId;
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
    public void setConfirmTime(Date confirmTime)
    {
        this.confirmTime = confirmTime;
    }

    public Date getConfirmTime()
    {
        return confirmTime;
    }
    public void setConfirmBy(String confirmBy)
    {
        this.confirmBy = confirmBy;
    }

    public String getConfirmBy()
    {
        return confirmBy;
    }
    public void setAlertMessage(String alertMessage)
    {
        this.alertMessage = alertMessage;
    }

    public String getAlertMessage()
    {
        return alertMessage;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("alertId", getAlertId())
                .append("deviceId", getDeviceId())
                .append("deviceNum", getDeviceNum())
                .append("ruleId", getRuleId())
                .append("triggerValue", getTriggerValue())
                .append("level", getLevel())
                .append("alertTime", getAlertTime())
                .append("confirmStatus", getConfirmStatus())
                .append("confirmTime", getConfirmTime())
                .append("confirmBy", getConfirmBy())
                .append("alertMessage", getAlertMessage())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}

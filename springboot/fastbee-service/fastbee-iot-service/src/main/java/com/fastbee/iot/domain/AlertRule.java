package com.fastbee.iot.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fastbee.common.annotation.Excel;
import com.fastbee.common.core.domain.BaseEntity;

/**
 * 告警规则对象 iot_alert_rule
 *
 * @author system
 * @date 2026-04-16
 */
@ApiModel(value = "AlertRule", description = "告警规则对象 iot_alert_rule")
public class AlertRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 规则ID */
    @ApiModelProperty("规则ID")
    private Long ruleId;

    /** 设备ID（可选，为空则按产品维度匹配） */
    @ApiModelProperty("设备ID（可选，为空则按产品维度匹配）")
    private Long deviceId;

    /** 设备名称 */
    @ApiModelProperty("设备名称")
    private String deviceName;

    /** 产品ID */
    @ApiModelProperty("产品ID")
    private Long productId;

    /** 产品名称 */
    @ApiModelProperty("产品名称")
    private String productName;

    /** 物模型属性标识符 */
    @ApiModelProperty("物模型属性标识符")
    @Excel(name = "物模型属性标识符")
    private String identifier;

    /** 比较运算符（大于/小于/等于/介于） */
    @ApiModelProperty("比较运算符（大于/小于/等于/介于）")
    @Excel(name = "比较运算符")
    private String operator;

    /** 阈值 */
    @ApiModelProperty("阈值")
    @Excel(name = "阈值")
    private String threshold;

    /** 告警级别（info/warning/critical） */
    @ApiModelProperty("告警级别（info/warning/critical）")
    @Excel(name = "告警级别")
    private String level;

    /** 是否启用 */
    @ApiModelProperty("是否启用")
    @Excel(name = "是否启用")
    private Integer enable;

    /** 告警消息模板 */
    @ApiModelProperty("告警消息模板")
    @Excel(name = "告警消息模板")
    private String messageTemplate;

    /** 删除标志（0代表存在 2代表删除） */
    @ApiModelProperty("删除标志")
    private String delFlag;

    public void setRuleId(Long ruleId)
    {
        this.ruleId = ruleId;
    }

    public Long getRuleId()
    {
        return ruleId;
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
    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public Long getProductId()
    {
        return productId;
    }
    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getProductName()
    {
        return productName;
    }
    public void setIdentifier(String identifier)
    {
        this.identifier = identifier;
    }

    public String getIdentifier()
    {
        return identifier;
    }
    public void setOperator(String operator)
    {
        this.operator = operator;
    }

    public String getOperator()
    {
        return operator;
    }
    public void setThreshold(String threshold)
    {
        this.threshold = threshold;
    }

    public String getThreshold()
    {
        return threshold;
    }
    public void setLevel(String level)
    {
        this.level = level;
    }

    public String getLevel()
    {
        return level;
    }
    public void setEnable(Integer enable)
    {
        this.enable = enable;
    }

    public Integer getEnable()
    {
        return enable;
    }
    public void setMessageTemplate(String messageTemplate)
    {
        this.messageTemplate = messageTemplate;
    }

    public String getMessageTemplate()
    {
        return messageTemplate;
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
            .append("ruleId", getRuleId())
            .append("deviceId", getDeviceId())
            .append("deviceName", getDeviceName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("identifier", getIdentifier())
            .append("operator", getOperator())
            .append("threshold", getThreshold())
            .append("level", getLevel())
            .append("enable", getEnable())
            .append("messageTemplate", getMessageTemplate())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
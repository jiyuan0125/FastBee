package com.fastbee.iot.domain;

import com.fastbee.common.annotation.Excel;
import com.fastbee.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 告警规则对象 iot_alert_rule
 * 
 * @author kerwincui
 * @date 2024-04-16
 */
public class AlertRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 规则ID */
    private Long ruleId;

    /** 设备ID */
    @Excel(name = "设备ID")
    private Long deviceId;

    /** 设备编号 */
    @Excel(name = "设备编号")
    private String deviceNum;

    /** 产品ID */
    @Excel(name = "产品ID")
    private Long productId;

    /** 物模型属性标识符 */
    @Excel(name = "物模型属性标识符")
    private String propertyId;

    /** 比较运算符（大于/小于/等于/介于） */
    @Excel(name = "比较运算符")
    private String operator;

    /** 阈值1 */
    @Excel(name = "阈值1")
    private String threshold1;

    /** 阈值2（用于介于操作符） */
    @Excel(name = "阈值2")
    private String threshold2;

    /** 告警级别（info/warning/critical） */
    @Excel(name = "告警级别")
    private String level;

    /** 是否启用（1=启用，0=禁用） */
    @Excel(name = "是否启用", readConverterExp = "1=启用，0=禁用")
    private Integer enable;

    /** 告警消息模板 */
    @Excel(name = "告警消息模板")
    private String messageTemplate;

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
    public void setDeviceNum(String deviceNum)
    {
        this.deviceNum = deviceNum;
    }

    public String getDeviceNum()
    {
        return deviceNum;
    }
    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public Long getProductId()
    {
        return productId;
    }
    public void setPropertyId(String propertyId)
    {
        this.propertyId = propertyId;
    }

    public String getPropertyId()
    {
        return propertyId;
    }
    public void setOperator(String operator)
    {
        this.operator = operator;
    }

    public String getOperator()
    {
        return operator;
    }
    public void setThreshold1(String threshold1)
    {
        this.threshold1 = threshold1;
    }

    public String getThreshold1()
    {
        return threshold1;
    }
    public void setThreshold2(String threshold2)
    {
        this.threshold2 = threshold2;
    }

    public String getThreshold2()
    {
        return threshold2;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("ruleId", getRuleId())
                .append("deviceId", getDeviceId())
                .append("deviceNum", getDeviceNum())
                .append("productId", getProductId())
                .append("propertyId", getPropertyId())
                .append("operator", getOperator())
                .append("threshold1", getThreshold1())
                .append("threshold2", getThreshold2())
                .append("level", getLevel())
                .append("enable", getEnable())
                .append("messageTemplate", getMessageTemplate())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}

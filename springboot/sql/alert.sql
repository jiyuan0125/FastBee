-- 告警规则表
CREATE TABLE `iot_alert_rule` (
  `rule_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '规则ID',
  `device_id` bigint(20) DEFAULT NULL COMMENT '设备ID',
  `device_num` varchar(255) DEFAULT NULL COMMENT '设备编号',
  `product_id` bigint(20) DEFAULT NULL COMMENT '产品ID',
  `property_id` varchar(255) NOT NULL COMMENT '属性ID',
  `operator` varchar(10) NOT NULL COMMENT '运算符',
  `threshold1` varchar(255) NOT NULL COMMENT '阈值1',
  `threshold2` varchar(255) DEFAULT NULL COMMENT '阈值2（用于介于操作符）',
  `level` varchar(20) NOT NULL COMMENT '告警级别',
  `enable` int(11) DEFAULT '1' COMMENT '是否启用（1=启用，0=禁用）',
  `message_template` varchar(255) NOT NULL COMMENT '告警消息模板',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`rule_id`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_device_id` (`device_id`),
  KEY `idx_enable` (`enable`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='告警规则表';

-- 告警记录表
CREATE TABLE `iot_alert_log` (
  `alert_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '告警ID',
  `device_id` bigint(20) NOT NULL COMMENT '设备ID',
  `device_num` varchar(255) NOT NULL COMMENT '设备编号',
  `rule_id` bigint(20) NOT NULL COMMENT '规则ID',
  `trigger_value` varchar(255) NOT NULL COMMENT '触发值',
  `level` varchar(20) NOT NULL COMMENT '告警级别',
  `alert_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '告警时间',
  `confirm_status` int(11) DEFAULT '0' COMMENT '确认状态（0=未确认，1=已确认）',
  `confirm_by` varchar(50) DEFAULT NULL COMMENT '确认人',
  `confirm_time` datetime DEFAULT NULL COMMENT '确认时间',
  `alert_message` varchar(255) NOT NULL COMMENT '告警消息',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`alert_id`),
  KEY `idx_rule_id` (`rule_id`),
  KEY `idx_device_id` (`device_id`),
  KEY `idx_level` (`level`),
  KEY `idx_confirm_status` (`confirm_status`),
  KEY `idx_alert_time` (`alert_time`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='告警记录表';

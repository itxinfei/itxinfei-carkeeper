package com.itxinfei.model.shop.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * serviceOrderLog
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_service_order_log")
public class ServiceOrderLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id



    @TableField("handle_time")
	private java.util.Date handleTime;//操作日期

    @TableField("description")
	private String description;//描述

    @TableField("order_status")
	private String orderStatus;//订单状态

    @TableField("order_id")
	private Long orderId;//订单id

    @TableField("user_id")
	private Long userId;//操作员id

    @TableField("user_realname")
	private String userRealname;//操作员名称



}

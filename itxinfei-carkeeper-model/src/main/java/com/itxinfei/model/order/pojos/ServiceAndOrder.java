package com.itxinfei.model.order.pojos;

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
@TableName("tb_service_order")
public class ServiceAndOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id


    @TableField("order_id")
	private Long orderId;

    @TableField("service_id")
	private Long serviceId;


}

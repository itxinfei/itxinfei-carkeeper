package com.itxinfei.model.order.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * partOrder
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_part_order")
public class PartAndOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //配件与订单中间表id



    @TableField("part_id")
	private Long partId;//配件id

    @TableField("order_id")
	private Long orderId;//订单id



}

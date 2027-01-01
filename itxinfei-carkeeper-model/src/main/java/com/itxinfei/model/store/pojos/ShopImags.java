package com.itxinfei.model.store.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * shopImags
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_shop_imags")
public class ShopImags implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Integer id; //id



    @TableField("imags")
	private String imags;//imags



}

package com.itxinfei.model.shop.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * catalog
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("service_catalog")
public class Catalog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id

    @TableField("special")
    private String special;

    @TableField("name")
	private String name;//服务商名称

    @TableField("price")
	private Integer price;//价格

    @TableField("enable")
	private Short enable;//上下架 0为下架 1为上架

    @TableField("parent_son_id")
	private Long parentSonId;



}

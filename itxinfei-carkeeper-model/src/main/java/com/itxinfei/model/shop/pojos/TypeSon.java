package com.itxinfei.model.shop.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * typeSon
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("service_type_son")
public class TypeSon implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id

    @TableField("parent_id")
    private Integer parentId;

    @TableField("name")
	private String name;//子分类名称

    @TableField("code")
	private String code;//子分类编号


    @TableField("common")
	private Boolean common;//是否通用  0为通用 1为不通用

    @TableField("create_time")
	private java.util.Date createTime;//创建时间

    @TableField("update_time")
	private java.util.Date updateTime;//修改时间



}

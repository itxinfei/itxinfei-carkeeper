package com.itxinfei.model.operations.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * blogCategory
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_blog_category")
public class BlogCategory implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //主键id

    @TableField("name")
	private String name;//分类名称

    @TableField("description")
	private String description;//描述

    @TableField("create_time")
	private Date createTime;//创建时间

    @TableField("update_time")
	private Date updateTime;//更新时间



}

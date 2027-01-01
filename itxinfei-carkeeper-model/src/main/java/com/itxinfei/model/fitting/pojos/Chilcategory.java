package com.itxinfei.model.fitting.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * chilcategory
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("fitting_chilCategory")
public class Chilcategory implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Integer id; //主键Id



    @TableField("category_code")
	private Integer categoryCode;//一级分类编码 

    @TableField("chilCategory_code")
	private Integer chilCategoryCode;//二级分类编码

    @TableField("chilCategory_name")
	private String chilCategoryName;//二级分类名称

    @TableField("sort")
	private Integer sort;//排序

    @TableField("image")
	private String image;//图片

    @TableField("create_time")
	private java.util.Date createTime;//创建时间

    @TableField("update_time")
	private java.util.Date updateTime;//最后创建时间



}

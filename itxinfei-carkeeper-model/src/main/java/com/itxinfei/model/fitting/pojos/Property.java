package com.itxinfei.model.fitting.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * property
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("chilCategory_property")
public class Property implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Integer id; //主键Id



    @TableField("chilCategory_id")
	private Integer chilCategoryId;//二级分类id

    @TableField("attribute_name")
	private String attributeName;//属性名称

    @TableField("unit")
	private String unit;//计量单位

    @TableField("tab_option")
	private String tabOption;//选项: 多选项用@隔开(文本框没有选项)

    @TableField("default_option")
	private String defaultOption;//默认选项

    @TableField("is_search")
	private Byte isSearch;//是否可搜索

    @TableField("is_must")
	private Byte isMust;//是否必填

    @TableField("from_type")
	private Integer fromType;//选项: 文本框: 1 下拉框：2 单选框: 3 复选框 4 多行文本框：5

    @TableField("create_time")
	private java.util.Date createTime;//创建时间

    @TableField("update_time")
	private java.util.Date updateTime;//最后更新时间



}

package com.itxinfei.model.fitting.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;


/**
 * @Description: ChilcategoryDto
 * @Version: V1.0
 */
@Data
public class ChilcategoryDto extends PageRequestDto {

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

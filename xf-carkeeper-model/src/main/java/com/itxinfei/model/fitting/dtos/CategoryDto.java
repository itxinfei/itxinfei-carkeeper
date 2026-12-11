package com.itxinfei.model.fitting.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;


/**
 * @Description: CategoryDto
 * @Version: V1.0
 */
@Data
public class CategoryDto extends PageRequestDto {

    @TableId(value = "id", type = IdType.AUTO)
	private Integer id; //主键id 



    @TableField("category_code")
	private Integer categoryCode;//配件分类编码

    @TableField("category_name")
	private String categoryName;//配件分类名称

    @TableField("type")
	private String type;//类型

    @TableField("sort")
	private Integer sort;//排序
}

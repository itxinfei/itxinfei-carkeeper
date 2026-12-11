package com.itxinfei.model.operations.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;


/**
 * @Description: BlogCategoryDto
 * @Version: V1.0
 */
@Data
public class BlogCategoryDto extends PageRequestDto {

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

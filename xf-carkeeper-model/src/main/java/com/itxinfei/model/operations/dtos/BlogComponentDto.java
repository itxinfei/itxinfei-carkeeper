package com.itxinfei.model.operations.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;


/**
 * @Description: BlogComponentDto
 * @Version: V1.0
 */
@Data
public class BlogComponentDto extends PageRequestDto {

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //主键id

    @TableField("blog_id")
	private Long blogId;//文章id

    @TableField("component_id")
	private Long componentId;//配件id


}

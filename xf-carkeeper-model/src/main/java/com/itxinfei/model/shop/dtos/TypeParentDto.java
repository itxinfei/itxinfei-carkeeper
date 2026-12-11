package com.itxinfei.model.shop.dtos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.itxinfei.model.common.dtos.PageRequestDto;
import lombok.Data;


/**
 * @Description: TypeParentDto
 * @Version: V1.0
 */
@Data
public class TypeParentDto extends PageRequestDto {

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id



    @TableField("code")
	private String code;//分类编码

    @TableField("name")
	private String name;//分类名称

    @TableField("create_time")
	private java.util.Date createTime;//创建时间

    @TableField("update_time")
	private java.util.Date updateTime;//修改时间


}

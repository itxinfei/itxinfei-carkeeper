package com.itxinfei.model.shop.dtos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.itxinfei.model.common.dtos.PageRequestDto;
import lombok.Data;


/**
 * @Description: TypeSonDto
 * @Version: V1.0
 */
@Data
public class TypeSonDto extends PageRequestDto {

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id


    @TableField("name")
	private String name;//子分类名称

    private Integer parentId;

    @TableField("code")
	private String code;//子分类编号

    @TableField("common")
	private Boolean common;//是否通用  0为通用 1为不通用


}

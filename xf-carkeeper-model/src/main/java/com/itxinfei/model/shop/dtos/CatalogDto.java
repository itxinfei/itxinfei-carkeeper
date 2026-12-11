package com.itxinfei.model.shop.dtos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.itxinfei.model.common.dtos.PageRequestDto;
import lombok.Data;


/**
 * @Description: CatalogDto
 * @Version: V1.0
 */
@Data
public class CatalogDto extends PageRequestDto {

    @TableField("name")
	private String name;//服务商名称


	private String typeSonCode;

	private String typeSonName;

	private String typeParentName;


}

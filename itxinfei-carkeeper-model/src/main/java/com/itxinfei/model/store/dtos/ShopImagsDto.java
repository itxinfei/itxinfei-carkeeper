package com.itxinfei.model.store.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;


/**
 * @Description: ShopImagsDto
 * @Version: V1.0
 */
@Data
public class ShopImagsDto extends PageRequestDto {

    @TableId(value = "id", type = IdType.AUTO)
	private Integer id; //id



    @TableField("imags")
	private String imags;//imags


}

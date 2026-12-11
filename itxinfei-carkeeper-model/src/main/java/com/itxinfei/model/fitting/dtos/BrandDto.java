package com.itxinfei.model.fitting.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;


/**
 * @Description: BrandDto
 * @Version: V1.0
 */
@Data
public class BrandDto extends PageRequestDto {

    @TableId(value = "id", type = IdType.AUTO)
	private Integer id; //主键id

    @TableField("brand_code")
	private Integer brandCode;//品牌编码

    @TableField("brand_name")
	private String brandName;//品牌名称

    @TableField("sort")
	private Integer sort;//排序

    @TableField("image")
	private String image;//图片url

    @TableField("create_time")
	private java.util.Date createTime;//创建时间

    @TableField("update_time")
	private java.util.Date updateTime;//最后更新时间


}

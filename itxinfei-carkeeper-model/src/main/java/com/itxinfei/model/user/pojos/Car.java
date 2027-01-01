package com.itxinfei.model.user.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * car
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_car")
public class Car implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id



    @TableField("brand_type_id")
	private Long brandTypeId;//子品牌id

    @TableField("name")
	private String name;//名称

    @TableField("code")
	private String code;//车牌号

    @TableField("series")
	private String series;//系列

    @TableField("mode")
	private String mode;//型号

    @TableField("img_url")
	private String imgUrl;//图片

    @TableField("engine_code")
	private String engineCode;//发动机号

    @TableField("frame_code")
	private String frameCode;//VIN码

    @TableField("insurance_company_id")
	private Long insuranceCompanyId;//保险公司id

    @TableField("insurance_finish_date")
	private java.util.Date insuranceFinishDate;//保险期限

    @TableField("user_id")
	private Long userId;//所属用户id

    @TableField("is_default")
	private String isDefault;//是否默认



}

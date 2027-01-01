package com.itxinfei.model.shop.pojos;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * store
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_store")
public class Store implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField(value = "code" )
    private Long code; //门店编码



    @TableField("id")
    private Long id;//id


    @TableField("name")
    private String name;//门店全称

    @TableField("simple_name")
    private String simpleName;//门店简称


    @TableField("img_url")
    private String imgUrl;//门店图片

    @TableField("province")
    private String province;//省

    @TableField("city")
    private String city;//市

    @TableField("county")
    private String county;//区县

    @TableField("address")
    private String address;//地址

    @TableField("address_longitude")
    private Double addressLongitude;//经度

    @TableField("address_latitude")
    private Double addressLatitude;//维度

    @TableField("city_code")
    private String cityCode;//城市编码

    @TableField("contact_name")
    private String contactName;//联系人

    @TableField("contact_phone")
    private String contactPhone;//联系电话

    @TableField("type_lab")
    private Integer typeLab;//类型标签

    @TableField("type")
    private String type;//类别 1汽修厂 2配件商

    @TableField("is_chain")
    private String isChain;//是否连锁

    @TableField("source")
    private String source;//来源

    @TableField("status")
    private String status;//状态

    @TableField("flag")
    private Short flag;

    @TableField("create_time")
    private Date createTime;

    @TableField("business_license_url")
    private String businessLicenseUrl;

    @TableField("corporation_obverse_url")
    private String corporationObverseUrl;

    @TableField("corporation_back_url")
    private String corporationBackUrl;

}

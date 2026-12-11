package com.itxinfei.model.shop.dtos;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;


/**
 * @Description: StoreDto
 * @Version: V1.0
 */
@Data
public class StoreDto extends PageRequestDto {

	private Long id; //id

    /**
     * 门店编码
     */
    @TableField("code")
    private Long code;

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


    /**
     * 当前状态
     0.审核通过
     1.审核失败
     2.待审核
     */
    @TableField("flag")
    private Short flag;

    private String businessLicenseUrl;//营业执照图片
    private String corporationObverseUrl;//法人代表正面图片
    private String corporationBackUrl;//法人代表背面图片

}

package com.itxinfei.model.store.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * storeDetail
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_store_detail")
public class StoreDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //门店id



    @TableField("labels")
	private String labels;//标签列表

    @TableField("business_license_url")
	private String businessLicenseUrl;//营业执照图片

    @TableField("corporation_obverse_url")
	private String corporationObverseUrl;//法人代表正面图片

    @TableField("corporation_back_url")
	private String corporationBackUrl;//法人代表背面图片

    @TableField("business_hours")
	private String businessHours;//营业时间

    @TableField("business_phone")
	private String businessPhone;//客服电话

    @TableField("is_rescue")
	private String isRescue;//支持救援

    @TableField("rescue_hours")
	private String rescueHours;//救援时间

    @TableField("rescue_phone")
	private String rescuePhone;//救援电话

    @TableField("introduce")
	private String introduce;//公司简介



}

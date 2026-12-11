package com.itxinfei.model.shop.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tb_service_detail")
public class ServiceDetail {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("service_info")
    private String serviceInfo;


    @TableField("service_price")
    private Integer servicePrice;

    @TableField("service_id")
    private Long serviceId;
}

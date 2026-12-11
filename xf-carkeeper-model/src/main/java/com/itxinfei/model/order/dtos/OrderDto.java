package com.itxinfei.model.order.dtos;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.model.common.dtos.PageRequestDto;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


/**
 * @Description: OrderDto
 * @Version: V1.0
 */

@Data
public class OrderDto extends PageRequestDto {

    @TableField("code")
	private String code;//订单编号

    @TableField("store_name")
	private String storeName;//店铺名称

    @TableField("contact")
	private String contact;//客户名称

    @TableField("create_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    @JsonFormat(pattern ="yyyy-MM-dd hh:mm:ss",timezone = "GMT+8")
	private Date beginDate;

    @TableField("service_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    @JsonFormat(pattern ="yyyy-MM-dd hh:mm:ss",timezone = "GMT+8")
	private Date overDate;

    @TableField("order_status")
	private Integer orderStatus;//订单状态

    @TableField("pay_status")
    private Integer payStatus;//支付状态

    @TableField("type")
    private Integer type;//类型 1 服务 2配件



}

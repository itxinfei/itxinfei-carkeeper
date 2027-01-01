package com.itxinfei.model.order.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * order
 * </p>
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("tb_order")
public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
	private Long id; //id

    @TableField("code")
	private String code;//订单编号

    @TableField("store_id")
	private Long storeId;//店铺id

    @TableField("store_name")
	private String storeName;//店铺名称

    @TableField("store_tel")
	private String storeTel;//店铺电话

    @TableField("user_id")
	private Long userId;//

    @TableField("contact")
	private String contact;//客户名称

    @TableField("contact_tel")
	private String contactTel;//客户电话

    @TableField("create_date")
	private Date createDate;//创建日期

    @TableField("service_date")
	private Date serviceDate;//服务日期

    @TableField("pay_date")
	private Date payDate;//支付日期

    @TableField("money")
	private Integer money;//订单金额（分）

    @TableField("type")
	private Integer type;//类型 1 服务 2配件

    @TableField("pay_status")
	private Integer payStatus;//支付状态

    @TableField("order_status")
	private Integer orderStatus;//订单状态

    @TableField("receiver_id")
    private Long receiverId;

    @TableField("car_id")
    private Long carId;

    @TableField("is_close")
    private Integer isClose;


}

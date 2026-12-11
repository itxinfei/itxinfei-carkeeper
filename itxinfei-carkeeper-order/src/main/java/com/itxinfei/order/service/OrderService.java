package com.itxinfei.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.order.dtos.OrderDto;
import com.itxinfei.model.order.pojos.Order;

/**
 * @Description:
 * @Version: V1.0
 */
public interface OrderService extends IService<Order> {

    /**
     * 关闭未处理过期服务订单
     * @param orderId
     * @return
     */
    public ResponseResult closeServiceOrder(Long orderId);

    /**
     * 查询服务订单详情
     * @param orderId
     * @return
     */
    public ResponseResult findServiceOrderInfo(Long orderId);

    /**
     * 查询配件订单详情
     * @param orderId
     * @return
     */
    public ResponseResult findPartOrderInfo(Long orderId);

    /**
     * 查询订单列表
     *  1服务  2配件
     * @param dto
     * @return
     */
    public ResponseResult findPartOrderPage(OrderDto dto);

    /**
     * 查询服务订单业务中的 未处理订单列表
     *
     * @param dto
     * @return
     */
    ResponseResult findNotProcessPage(OrderDto dto);


}

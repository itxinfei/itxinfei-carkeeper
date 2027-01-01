package com.itxinfei.apis.order;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.order.dtos.OrderDto;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * order管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface OrderControllerApi {

    /**
     * 关闭未处理过期服务订单
     * @param orderId
     * @return
     */
    public ResponseResult closeServiceOrder(Long orderId);

    /**
     * 查询服务订单业务中的 未处理订单列表
     *
     * @param dto
     * @return
     */
    public ResponseResult findNotProcessPage(@RequestBody OrderDto dto);

    /**
     * 查询订单详情
     * @param orderId
     * @return
     */
    public ResponseResult findPartOrderInfo(Integer orderStatus,Long orderId);

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPartOrderPage(OrderDto dto);

}

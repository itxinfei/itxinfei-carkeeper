package com.itxinfei.apis.shop;

import com.itxinfei.model.order.dtos.PartAndOrderDto;

import java.util.Map;

/**
 * part管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface PartControllerApi {

    /**
     * 查询配件集合
     * @param partAndOrderDto
     * @return
     */
    public Map findPartsAndStore(PartAndOrderDto partAndOrderDto);

}

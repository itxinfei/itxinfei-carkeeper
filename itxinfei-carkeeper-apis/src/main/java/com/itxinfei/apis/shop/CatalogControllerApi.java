package com.itxinfei.apis.shop;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.es.pojo.CatalogVo;
import com.itxinfei.model.shop.dtos.CatalogDto;
import com.itxinfei.model.shop.pojos.Catalog;

/**
 * catalog管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface CatalogControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(CatalogDto dto);


    /**
     * 修改
     * @param  catalogVo
     * @return
     */
    public ResponseResult update(CatalogVo catalogVo);


}

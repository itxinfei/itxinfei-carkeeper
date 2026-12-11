package com.itxinfei.apis.shop;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.es.pojo.CatalogSearchDto;

public interface CatalogSearchControllerApi {
    /**
     *  搜索服务
     * @param
     * @return
     */
    public ResponseResult search(CatalogSearchDto catalogSearchDto);
}

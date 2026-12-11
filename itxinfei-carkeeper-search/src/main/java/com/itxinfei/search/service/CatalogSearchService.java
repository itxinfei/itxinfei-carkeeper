package com.itxinfei.search.service;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.es.pojo.CatalogSearchDto;

public interface CatalogSearchService {

    /**
     ES文章分页搜索
     @return
     */
    ResponseResult search(CatalogSearchDto catalogSearchDto);
}

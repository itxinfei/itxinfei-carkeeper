package com.itxinfei.search.controller;

import com.itxinfei.apis.shop.CatalogControllerApi;
import com.itxinfei.apis.shop.CatalogSearchControllerApi;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.es.pojo.CatalogSearchDto;
import com.itxinfei.model.shop.dtos.CatalogDto;
import com.itxinfei.model.shop.pojos.Catalog;
import com.itxinfei.search.service.CatalogSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search")
public class CatalogSearchController implements CatalogSearchControllerApi {

    @Autowired
    CatalogSearchService catalogSearchService;

    /**
     * 搜索服务
     *
     * @param catalogSearchDto@return
     */
    @PostMapping("/search")
    @Override
    public ResponseResult search(@RequestBody CatalogSearchDto catalogSearchDto) {

        return catalogSearchService.search(catalogSearchDto);
    }
}

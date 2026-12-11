package com.itxinfei.search.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.model.es.pojo.CatalogVo;
import com.itxinfei.model.shop.dtos.CatalogDto;
import com.itxinfei.model.shop.pojos.Catalog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description:
 * @Version: V1.0
 */
public interface CatalogMapper extends BaseMapper<Catalog> {


    public List<CatalogVo> findCatalog(@Param("dto") CatalogDto dto, @Param("start") int start, @Param("count") int count);
}

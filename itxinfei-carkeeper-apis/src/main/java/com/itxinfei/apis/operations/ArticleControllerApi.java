package com.itxinfei.apis.operations;

import com.itxinfei.model.operations.dtos.ArticleDto;
import com.itxinfei.model.operations.pojos.Article;
import com.itxinfei.model.common.dtos.ResponseResult;

/**
 * article管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ArticleControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(ArticleDto dto);

    /**
     * 新增或修改
     * @param  dto
     * @return
     */
    public ResponseResult save(ArticleDto dto);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Long id);
}

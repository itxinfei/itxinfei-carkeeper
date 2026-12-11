package com.itxinfei.operations.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.operations.dtos.ArticleDto;
import com.itxinfei.model.operations.pojos.Article;
import com.itxinfei.model.common.dtos.ResponseResult;

/**
 * @Description:
 * @Version: V1.0
 */
public interface ArticleService extends IService<Article> {

    /**
     * 查询列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(ArticleDto dto);

    /**
     * 新增或修改
     * @param dto
     * @return
     */
    public ResponseResult saveArticle(ArticleDto dto);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Long id);

}

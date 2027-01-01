package com.itxinfei.apis.operations;

import com.itxinfei.model.operations.dtos.BlogCategoryDto;
import com.itxinfei.model.operations.pojos.BlogCategory;
import com.itxinfei.model.common.dtos.ResponseResult;

/**
 * blogCategory管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface BlogCategoryControllerApi {

    /**
     * 查询所有分类
     * @return
     */
    public ResponseResult findAll();

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(BlogCategoryDto dto);

    /**
     * 新增或修改
     * @param  blogCategory
     * @return
     */
    public ResponseResult save(BlogCategory blogCategory);


    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Long id);
}

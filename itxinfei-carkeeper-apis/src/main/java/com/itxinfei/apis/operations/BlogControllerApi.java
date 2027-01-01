package com.itxinfei.apis.operations;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.operations.dtos.BlogDto;
import com.itxinfei.model.operations.dtos.BlogInfoDto;

/**
 * blog管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface BlogControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(BlogInfoDto dto);

    /**
     * 查询文章详情
     * @param id
     * @return
     */
    public ResponseResult findBlogById(Long id);

    /**
     * 新增或修改
     * @param  dto
     * @return
     */
    public ResponseResult save(BlogDto dto);

    /**
     * 发布或取消
     * @param dto
     * @return
     */
    public ResponseResult isPublish(BlogDto dto);

}

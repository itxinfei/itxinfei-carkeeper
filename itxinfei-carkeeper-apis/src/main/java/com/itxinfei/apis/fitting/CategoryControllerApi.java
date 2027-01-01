package com.itxinfei.apis.fitting;

import com.itxinfei.model.fitting.dtos.CategoryDto;
import com.itxinfei.model.fitting.pojos.Category;
import com.itxinfei.model.common.dtos.ResponseResult;

/**
 * category管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface CategoryControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(CategoryDto dto);

    /**
     * 新增
     * @param  category
     * @return
     */
    public ResponseResult save(Category category);

    /**
     * 修改
     * @param  category
     * @return
     */
    public ResponseResult update(Category category);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);


    /**
     * 查询所有配件类型
     * @return
     */
    public ResponseResult findAllType();
}

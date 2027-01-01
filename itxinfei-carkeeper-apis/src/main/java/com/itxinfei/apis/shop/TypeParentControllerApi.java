package com.itxinfei.apis.shop;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.shop.dtos.TypeParentDto;
import com.itxinfei.model.shop.pojos.TypeParent;

/**
 * typeParent管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface TypeParentControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(TypeParentDto dto);

    /**
     * 新增
     * @param  typeParent
     * @return
     */
    public ResponseResult save(TypeParent typeParent);

    /**
     * 修改
     * @param  typeParent
     * @return
     */
    public ResponseResult update(TypeParent typeParent);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);
}

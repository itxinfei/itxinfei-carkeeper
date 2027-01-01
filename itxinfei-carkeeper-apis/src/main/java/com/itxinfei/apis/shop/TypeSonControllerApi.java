package com.itxinfei.apis.shop;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.shop.dtos.TypeSonDto;
import com.itxinfei.model.shop.pojos.TypeSon;

/**
 * typeSon管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface TypeSonControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(TypeSonDto dto);

    /**
     * 新增
     * @param  typeSon
     * @return
     */
    public ResponseResult save(TypeSon typeSon);

    /**
     * 修改
     * @param  typeSon
     * @return
     */
    public ResponseResult update(TypeSon typeSon);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Long id);
}

package com.itxinfei.apis.fitting;

import com.itxinfei.model.fitting.dtos.PropertyDto;
import com.itxinfei.model.fitting.pojos.Property;
import com.itxinfei.model.common.dtos.ResponseResult;

/**
 * property管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface PropertyControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(PropertyDto dto);

    /**
     * 新增
     * @param  property
     * @return
     */
    public ResponseResult save(Property property);

    /**
     * 修改
     * @param  property
     * @return
     */
    public ResponseResult update(Property property);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);
}

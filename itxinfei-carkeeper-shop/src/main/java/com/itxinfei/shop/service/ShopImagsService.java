package com.itxinfei.shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.store.dtos.ShopImagsDto;
import com.itxinfei.model.store.pojos.ShopImags;

/**
 * @Description:
 * @Version: V1.0
 */
public interface ShopImagsService extends IService<ShopImags> {

    /**
     * 查询列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(ShopImagsDto dto);

    /**
     * 新增
     * @param shopImags
     * @return
     */
    public ResponseResult insert(ShopImags shopImags);

    /**
     * 修改
     * @param shopImags
     * @return
     */
    public ResponseResult update(ShopImags shopImags);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);

}

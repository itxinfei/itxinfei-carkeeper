package com.itxinfei.apis.fitting;

import com.itxinfei.model.fitting.dtos.DirectoryDto;
import com.itxinfei.model.fitting.pojos.Directory;
import com.itxinfei.model.common.dtos.ResponseResult;

/**
 * directory管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface DirectoryControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(DirectoryDto dto);

    /**
     * 新增
     * @param  directory
     * @return
     */
    public ResponseResult save(Directory directory);

    /**
     * 修改
     * @param  directory
     * @return
     */
    public ResponseResult update(Directory directory);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);
}

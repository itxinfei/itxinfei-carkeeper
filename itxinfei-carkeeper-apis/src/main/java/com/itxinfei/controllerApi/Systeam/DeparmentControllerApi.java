package com.itxinfei.controllerApi.Systeam;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.SyDeparmentDto;
import com.itxinfei.model.systeam.pojo.SyDeparment;

public interface DeparmentControllerApi {

    public ResponseResult find(SyDeparmentDto syDeparmentDto);

    /**
     * 新增
     * @param  syDeparment
     * @return
     */
    public ResponseResult save(SyDeparment syDeparment);

    /**
     * 修改
     * @param syDeparment
     * @return
     */
    public ResponseResult update(SyDeparment syDeparment);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult del(Integer id);


}

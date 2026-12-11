package com.itxinfei.controllerApi.Systeam;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.SyDeparmentDto;
import com.itxinfei.model.systeam.dto.WorkerDto;
import com.itxinfei.model.systeam.pojo.SyDeparment;
import com.itxinfei.model.systeam.pojo.Worker;

public interface WorkerControllerApi {
    public ResponseResult find(WorkerDto workerDto);

    /**
     * 新增
     * @param  worker
     * @return
     */
    public ResponseResult save(Worker worker);

    /**
     * 修改
     * @param worker
     * @return
     */
    public ResponseResult update(Worker worker);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult del(Integer id);
}

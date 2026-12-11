package com.itxinfei.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.PageResponseResult;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.UserDto;
import com.itxinfei.model.systeam.dto.WorkerDto;
import com.itxinfei.model.systeam.pojo.User;
import com.itxinfei.model.systeam.pojo.Worker;
import lombok.Data;
import org.springframework.stereotype.Service;


public interface WorkerService extends IService<Worker> {
    PageResponseResult find(WorkerDto workerDto);

    ResponseResult insert(Worker worker);

    ResponseResult updated(Worker worker);

    ResponseResult del(Integer id);
}

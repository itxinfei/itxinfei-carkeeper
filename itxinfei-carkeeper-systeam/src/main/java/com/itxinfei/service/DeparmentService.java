package com.itxinfei.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.PageResponseResult;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.SyDeparmentDto;
import com.itxinfei.model.systeam.pojo.SyDeparment;
import org.springframework.stereotype.Service;


public interface DeparmentService extends IService<SyDeparment> {
    PageResponseResult find(SyDeparmentDto syDeparmentDto);

    ResponseResult insert(SyDeparment syDeparment);

    ResponseResult updated(SyDeparment syDeparment);

    ResponseResult del(Integer id);
}

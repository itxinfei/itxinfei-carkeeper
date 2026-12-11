package com.itxinfei.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.LoginDto;
import com.itxinfei.model.systeam.pojo.LoginPojo;
import org.springframework.stereotype.Service;


public interface LoginService extends IService<LoginPojo> {

    ResponseResult login(LoginDto login);


}

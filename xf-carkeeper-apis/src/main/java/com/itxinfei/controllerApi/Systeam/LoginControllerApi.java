package com.itxinfei.controllerApi.Systeam;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.LoginDto;


public interface LoginControllerApi {
    ResponseResult login(LoginDto login);

}

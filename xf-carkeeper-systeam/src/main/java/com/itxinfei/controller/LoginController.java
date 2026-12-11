package com.itxinfei.controller;

import com.itxinfei.controllerApi.Systeam.LoginControllerApi;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.LoginDto;
import com.itxinfei.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/member")
@RestController
public class LoginController implements LoginControllerApi {
    @Autowired
    LoginService loginService;
    @PostMapping("/login")
    @Override
    public ResponseResult login(@RequestBody LoginDto login) {
        return loginService.login(login);
    }
}

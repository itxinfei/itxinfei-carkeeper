package com.itxinfei.service.iml;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.google.common.collect.Maps;
import com.itxinfei.mapper.LoginMapper;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.common.enums.AppHttpCodeEnum;
import com.itxinfei.model.systeam.dto.LoginDto;
import com.itxinfei.model.systeam.pojo.LoginPojo;
import com.itxinfei.service.LoginService;
import com.itxinfei.utils.common.AppJwtUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Map;

@Service
public class LoginServiceImplement extends ServiceImpl<LoginMapper, LoginPojo> implements LoginService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoginServiceImplement.class);

    @Override
    public ResponseResult login(LoginDto login) {
        if (login==null || StringUtils.isBlank (login.getPassword())) {
            return ResponseResult.errorResult(AppHttpCodeEnum.PARAM_REQUIRE, "用户名或密码不能为空");
        }
        LoginPojo loginPojo=getOne (Wrappers.<LoginPojo>lambdaQuery ().eq (LoginPojo::getName,login.getName ()));

        if (loginPojo == null) {
            return ResponseResult.errorResult (AppHttpCodeEnum.AP_USER_DATA_NOT_EXIST);
        }

        String pswd = DigestUtils.md5DigestAsHex((login.getPassword() + loginPojo.getSalt()).getBytes());
        log.info(pswd);
        if (loginPojo.getPassword().equals(pswd)) {
            Map<String, Object> map = Maps.newHashMap();
            loginPojo.setPassword("");
            loginPojo.setSalt("");
            map.put("token", AppJwtUtil.getToken(loginPojo.getId ().longValue ()));
            map.put("user", loginPojo);
            return ResponseResult.okResult(map);
        }
        return ResponseResult.errorResult (AppHttpCodeEnum.DATA_NOT_EXIST);

    }


}

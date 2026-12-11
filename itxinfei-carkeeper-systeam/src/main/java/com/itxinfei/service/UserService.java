package com.itxinfei.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.PageResponseResult;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.SyDeparmentDto;
import com.itxinfei.model.systeam.dto.UserDto;
import com.itxinfei.model.systeam.pojo.SyDeparment;
import com.itxinfei.model.systeam.pojo.User;
import org.springframework.stereotype.Service;


public interface UserService extends IService<User> {
    PageResponseResult find(UserDto userDto);

    ResponseResult insert(User user);

    ResponseResult updated(User user);

    ResponseResult del(Integer id);
}

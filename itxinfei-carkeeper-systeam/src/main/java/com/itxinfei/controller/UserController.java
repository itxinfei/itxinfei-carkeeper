package com.itxinfei.controller;

import com.itxinfei.controllerApi.Systeam.UserControllerApi;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.UserDto;
import com.itxinfei.model.systeam.pojo.User;
import com.itxinfei.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController implements UserControllerApi {
    @Autowired
    UserService userService;
    @PostMapping("/find")
    @Override
    public ResponseResult find(@RequestBody UserDto userDto) {
        return userService.find (userDto);
    }
   @PostMapping("/save")
    @Override
    public ResponseResult save(@RequestBody User user) {
        return userService.insert (user);
    }
   @PostMapping("/update")
    @Override
    public ResponseResult update(@RequestBody User user) {
        return userService.updated (user);
    }
  @GetMapping("/del/{id}")
    @Override
    public ResponseResult del(@PathVariable("id") Integer id) {
        return userService.del (id);
    }
}

package com.itxinfei.controllerApi.Systeam;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.SyDeparmentDto;
import com.itxinfei.model.systeam.dto.UserDto;
import com.itxinfei.model.systeam.pojo.SyDeparment;
import com.itxinfei.model.systeam.pojo.User;

public interface UserControllerApi {
    public ResponseResult find(UserDto userDto);

    /**
     * 新增
     * @param  user
     * @return
     */
    public ResponseResult save(User user);

    /**
     * 修改
     * @param user
     * @return
     */
    public ResponseResult update(User user);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult del(Integer id);

}

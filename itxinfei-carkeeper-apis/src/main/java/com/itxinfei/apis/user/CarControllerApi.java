package com.itxinfei.apis.user;

import com.itxinfei.model.user.pojos.Car;

/**
 * car管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface CarControllerApi {

    /**
     * 查询车主
     * @param carId
     * @return
     */
    public Car findCar( Long carId);

}

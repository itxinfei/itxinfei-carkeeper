package com.itxinfei.apis.user;

import com.itxinfei.model.user.pojos.Car;

/**
 * car管理接口
 * @author itxinfei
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

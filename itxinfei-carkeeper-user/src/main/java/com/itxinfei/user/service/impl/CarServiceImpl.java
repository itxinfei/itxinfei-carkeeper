package com.itxinfei.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itxinfei.model.user.pojos.Car;
import com.itxinfei.user.mapper.CarMapper;
import com.itxinfei.user.service.CarService;
import org.springframework.stereotype.Service;

/**
 * @Description:
 * @Version: V1.0
 */
@Service
public class CarServiceImpl extends ServiceImpl<CarMapper, Car> implements CarService {
}

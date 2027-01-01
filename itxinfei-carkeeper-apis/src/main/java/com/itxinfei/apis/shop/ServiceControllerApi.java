package com.itxinfei.apis.shop;

import com.itxinfei.model.order.dtos.ServiceAndOrderDto;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

/**
 * part管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ServiceControllerApi {

    /**
     * 查询服务集合
     * @param serviceAndOrderDto
     * @return
     */
    public Map findServiceAndStore(@RequestBody ServiceAndOrderDto serviceAndOrderDto);

}

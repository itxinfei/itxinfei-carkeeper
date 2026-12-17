package com.itxinfei.controller;

import com.itxinfei.controllerApi.Systeam.DeparmentControllerApi;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.systeam.dto.SyDeparmentDto;
import com.itxinfei.model.systeam.pojo.SyDeparment;
import com.itxinfei.service.DeparmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/deparment")
public class DeparmentController implements DeparmentControllerApi {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(DeparmentController.class);

    @Autowired
    DeparmentService deparmentService;
   @PostMapping("/find")
    @Override
    public ResponseResult find(@RequestBody SyDeparmentDto syDeparmentDto) {
        return deparmentService.find(syDeparmentDto);
    }
    @PostMapping("/save")
    @Override
    public ResponseResult save(@RequestBody SyDeparment syDeparment) {

        return deparmentService.insert(syDeparment);
    }
    @PostMapping("/update")
    @Override
    public ResponseResult update(@RequestBody SyDeparment syDeparment) {
        log.info(syDeparment.toString());
        return deparmentService.updated(syDeparment);
    }
    @GetMapping("/del/{id}")
    @Override
    public ResponseResult del(@PathVariable("id") Integer id) {
        return deparmentService.del(id);
    }


}

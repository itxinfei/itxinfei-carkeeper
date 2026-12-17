package com.itxinfei.shop.controller.v1;

import com.itxinfei.apis.shop.StoreControllerApi;
import com.itxinfei.common.exception.CustException;
import com.itxinfei.model.common.constants.shop.StoreConstants;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.common.enums.AppHttpCodeEnum;
import com.itxinfei.model.shop.dtos.StoreAuthDto;
import com.itxinfei.model.shop.dtos.StoreDto;
import com.itxinfei.model.shop.pojos.Store;
import com.itxinfei.shop.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@RestController
@RequestMapping("/api/v1/shop")
public class StoreControlelr implements StoreControllerApi {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(StoreControlelr.class);

    @Autowired
    StoreService storeService;


    /**
     * 主体审核通过
     *
     * @param dto
     * @return
     */
    @Override
    @PostMapping("/authPass")
    public ResponseResult authPass(@RequestBody StoreAuthDto dto) {
        return storeService.updateStatus(StoreConstants.STORE_AUTH_PASS, dto);
    }

    /**
     * 主体审核未通过
     *
     * @param dto
     * @return
     */
    @Override
    @PostMapping("/authFail")
    public ResponseResult authFail(@RequestBody StoreAuthDto dto) {
        return storeService.updateStatus(StoreConstants.STORE_AUTH_FAIL, dto);
    }

    /**
     * 查询待审核主体列表
     *
     * @param dto
     * @return
     */
    @Override
    @PostMapping("/findList")
    public ResponseResult findList(@RequestBody StoreDto dto) {
        return storeService.findList(dto);
    }

    /**
     * 根据主体编码进行查询
     *
     * @param code
     * @return
     */
    @Override
    @GetMapping("/{id}")
    public ResponseResult findByCode(@PathVariable("id") String code) {
        return storeService.findByCode(code);
    }

    /**
     * 查询列表
     * @param dto
     * @return
     */
    /**
     * 查询列表
     *
     * @param dto
     * @return
     */
    @PostMapping("/list")
    @Override
    public ResponseResult findPage(@RequestBody StoreDto dto) {
        return storeService.findStoreByPage(dto);
    }

    /**
     * 新增
     *
     * @param store
     * @return
     */
    @PostMapping("/save")
    @Override
    public ResponseResult save(@RequestBody Store store) {
        return storeService.insert(store);
    }

    /**
     * 修改
     *
     * @param store
     * @return
     */
    @Override
    @PostMapping("/update")
    public ResponseResult update(@RequestBody Store store) {
        return storeService.update(store);
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    @Override
    @GetMapping("/del/{id}")
    public ResponseResult deleteById(@PathVariable("id") Long id) {
        return storeService.deleteById(id);
    }

    /**
     * 图片上上传
     *
     * @param multipartFile MultipartFile
     * @return ResponseResult
     */
    @PostMapping("/upload_picture")
    @Override
    public ResponseResult uploadPicture(@RequestParam("multipartFile") MultipartFile multipartFile) {
        return storeService.uploadPicture(multipartFile);
    }

    @PostMapping("/delPicture")
    @Override
    public ResponseResult delPicture(@RequestBody StoreDto dto) {
        return storeService.delPicture(dto);
    }

    /**
     * 修改主体状态
     *
     * @param code   Long
     * @param status String
     * @return ResponseResult
     */
    @GetMapping("/status/{code}/{status}")
    @Override
    public ResponseResult updateStoreStatus(@PathVariable("code") Long code, @PathVariable("status") String status) {
        return storeService.updateStoreStatus(code, status);
    }

    /**
     * 编辑回显
     *
     * @param code Long
     * @return ResponseResult
     */
    @GetMapping("/status/{code}")
    @Override
    public ResponseResult getOneStore(@PathVariable("code") Long code) {
        return storeService.getOneStore(code);
    }

    @PostMapping("/loadExcel")
    @Override
    public void loadExcel(HttpServletResponse response, @RequestBody StoreDto dto) throws IOException {
        if (dto.getType().equals(StoreConstants.SEVER_THEME)) {
           storeService.loadServeExcel(response, dto);

        } else if (dto.getType().equals(StoreConstants.PARTS_THEME)) {
           storeService.loadPartExcel(response, dto);

        } else {
            CustException.cust(AppHttpCodeEnum.DATA_NOT_EXIST);
        }

    }



    @GetMapping("/excel")
    public ResponseResult loadExcel2(HttpServletResponse response) {
        try {
            return storeService.loadExcel(response);
        } catch (IOException e) {
            log.error("导出 Excel 失败", e);
        }
        return ResponseResult.errorResult(AppHttpCodeEnum.DATA_NOT_EXIST);
    }

}

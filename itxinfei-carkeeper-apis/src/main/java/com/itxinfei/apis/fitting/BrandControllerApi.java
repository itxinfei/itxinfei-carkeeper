package com.itxinfei.apis.fitting;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.fitting.dtos.BrandDto;
import com.itxinfei.model.fitting.pojos.Brand;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * brand管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface BrandControllerApi {

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(BrandDto dto);

    /**
     * 新增
     * @param  brand
     * @return
     */
    public ResponseResult save(Brand brand);

    /**
     * 修改
     * @param  brand
     * @return
     */
    public ResponseResult update(Brand brand);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);


    /**
     * 文件上传（图片）
     * @param multipartFile
     * @return
     */
    public ResponseResult fileUpLoad(@RequestParam MultipartFile multipartFile);
}

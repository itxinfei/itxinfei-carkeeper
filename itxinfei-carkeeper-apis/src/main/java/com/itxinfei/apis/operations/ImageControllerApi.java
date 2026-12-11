package com.itxinfei.apis.operations;

import com.itxinfei.model.common.dtos.ResponseResult;
import org.springframework.web.multipart.MultipartFile;

public interface ImageControllerApi {

    /**
     * 上传图片
     * @param multipartFile
     * @return
     */
    public ResponseResult uploadPicture(MultipartFile multipartFile);

}

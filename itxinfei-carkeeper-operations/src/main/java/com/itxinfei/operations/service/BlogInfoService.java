package com.itxinfei.operations.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.operations.dtos.BlogInfoDto;
import com.itxinfei.model.operations.pojos.Blog;

public interface BlogInfoService {

    /**
     * 查询列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(BlogInfoDto dto);
}

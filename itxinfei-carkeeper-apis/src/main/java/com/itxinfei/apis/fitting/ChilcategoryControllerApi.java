package com.itxinfei.apis.fitting;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.fitting.dtos.ChilcategoryDto;
import com.itxinfei.model.fitting.pojos.Chilcategory;
import org.springframework.web.multipart.MultipartFile;

/**
 * chilcategory管理接口
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ChilcategoryControllerApi {



    ResponseResult fileUpLoad(MultipartFile file);

    /**
     * 列表
     * @param dto
     * @return
     */
    public ResponseResult findPage(ChilcategoryDto dto);

    /**
     * 新增
     * @param  chilcategory
     * @return
     */
    public ResponseResult save(Chilcategory chilcategory);

    /**
     * 修改
     * @param  chilcategory
     * @return
     */
    public ResponseResult update(Chilcategory chilcategory);

    /**
     * 删除
     * @param id
     * @return
     */
    public ResponseResult deleteById(Integer id);
}

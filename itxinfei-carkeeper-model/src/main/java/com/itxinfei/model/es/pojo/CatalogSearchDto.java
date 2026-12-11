package com.itxinfei.model.es.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.itxinfei.model.common.annotation.IdEncrypt;
import com.itxinfei.model.common.dtos.PageRequestDto;
import lombok.Data;

import java.util.Date;

@Data
public class CatalogSearchDto extends PageRequestDto {

    // 设备ID
    @IdEncrypt
    Integer equipmentId;
    /**
     * 搜索服务商名称
     */
    @TableField("name")
    private String name;//服务商名称


    private String typeSonCode;

    private String typeSonName;

    private String typeParentName;


}

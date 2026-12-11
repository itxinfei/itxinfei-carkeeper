package com.itxinfei.model.systeam.dto;

import com.itxinfei.model.common.dtos.PageRequestDto;
import com.itxinfei.model.common.dtos.PageResponseResult;
import lombok.Data;

@Data
public class SyDeparmentDto extends PageRequestDto {
    private String name;
}

package com.itxinfei.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.model.systeam.dto.LoginDto;
import com.itxinfei.model.systeam.pojo.LoginPojo;
import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;

@Mapper
public interface LoginMapper extends BaseMapper<LoginPojo> {
}

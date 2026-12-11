package com.itxinfei.common.exception;

import com.itxinfei.model.common.enums.AppHttpCodeEnum;

/**
 * @Description:  抛异常工具类
 * @Version: V1.0
 */
public class CustException {

    public static void cust(AppHttpCodeEnum codeEnum) {
        throw new CustomException(codeEnum );
    }
}
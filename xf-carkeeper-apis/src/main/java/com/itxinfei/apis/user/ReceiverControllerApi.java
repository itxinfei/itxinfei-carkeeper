package com.itxinfei.apis.user;

import com.itxinfei.model.user.pojos.Receiver;

/**
 * receiver管理接口
 * @author hjl
 *
 */
public interface ReceiverControllerApi {

    /**
     * 查询收货方信息
     *
     * @param receiverId
     * @return
     */
    public Receiver findReceiver( Long receiverId);

}

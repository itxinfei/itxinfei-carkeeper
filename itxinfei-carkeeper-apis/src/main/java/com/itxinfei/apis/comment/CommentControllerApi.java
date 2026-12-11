package com.itxinfei.apis.comment;

import com.itxinfei.model.common.comment.dtos.CommentCommodityDto;
import com.itxinfei.model.common.comment.dtos.CommentServeDto;
import com.itxinfei.model.common.dtos.ResponseResult;

import java.text.ParseException;

public interface CommentControllerApi {

    /**
     * 按条件查询评价内容
     * @param dto
     * @return
     */
    public ResponseResult findAll(CommentServeDto dto) throws ParseException;

    /**
     * 按条件查询商品评价内容
     * @param dto
     * @return
     */
    public ResponseResult findCommodityAll(CommentCommodityDto dto) throws ParseException;

    /**
     * 配件评论/ 的查询
     * @param dto
     * @return
     */
    public ResponseResult Inquirecommodity(String dto);

    /**
     * 服务评论 的查询
     * @param dto
     * @return
     */
    public ResponseResult Inquire(String dto);

    /**
     * 服务评论 的删除
     * @param dto
     * @return
     */
    public ResponseResult delete(String dto);

    /**
     * 配件评论 的删除
     * @param dto
     * @return
     */
    public ResponseResult deletecommodity(String dto);
}

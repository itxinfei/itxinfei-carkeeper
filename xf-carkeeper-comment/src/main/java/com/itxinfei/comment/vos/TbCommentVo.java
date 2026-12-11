package com.itxinfei.comment.vos;

import com.itxinfei.comment.pojos.TbServeComment;
import lombok.Data;

@Data
public class TbCommentVo extends TbServeComment {

    /**
     * 0：点赞
     * 1：取消点赞
     */
    private Short operation;
}

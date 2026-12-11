package com.itxinfei.model.user.pojos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tb_user")
public class AdminUser {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id; //id



    @TableField("username")
    private String username;//用户名称

    @TableField("password")
    private String password;//密码

    @TableField("nickname")
    private String nickname;//昵称

    @TableField("head_img_url")
    private String headImgUrl;//头像地址

    @TableField("phone")
    private String phone;//电话

    @TableField("sex")
    private String sex;//性别

    @TableField("status")
    private String status;//状态

    @TableField("city_code")
    private String cityCode;//城市编码

    @TableField("source")
    private String source;//来源

    @TableField("open_id")
    private String openId;//微信openid

    @TableField("union_id")
    private String unionId;//关联id

    @TableField("app")
    private String app;//app

    @TableField("create_time")
    private java.util.Date createTime;//创建时间

    @TableField("update_time")
    private java.util.Date updateTime;//修改时间
}

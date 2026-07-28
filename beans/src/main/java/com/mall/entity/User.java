package com.mall.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "User对象")
public class User {
    @ApiModelProperty(required = false)
    private int userId;

    @ApiModelProperty(required = true, value = "用户名")
    private String username;

    @ApiModelProperty(required = true, value = "密码")
    private String password;

    @ApiModelProperty(value = "性别")
    private String userSex;

    @ApiModelProperty(value = "昵称")
    private String nickname;

    @ApiModelProperty(value = "真实姓名")
    private String realname;

    @ApiModelProperty(value = "手机号")
    private String userMobile;

    @ApiModelProperty(value = "邮箱")
    private String userEmail;

    @ApiModelProperty(value = "生日")
    private Date userBirth;

    @ApiModelProperty(value = "注册日期")
    private Date userRegtime;

    @ApiModelProperty(value = "更新日期")
    private Date userModtime;

    @ApiModelProperty(value = "图像")
    private String userImg;

}

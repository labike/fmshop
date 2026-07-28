package com.mall.controller;

import com.mall.entity.User;
import com.mall.service.UserService;
import com.mall.vo.ResultVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@ResponseBody
@RequestMapping("/user")
@Api(value = "用户管理接口", tags = "用户管理")
public class UserController {
    @Resource
    private UserService userService;

    @ApiOperation(value = "用户登录")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "string", name = "username", value = "登录账号", required = true),
            @ApiImplicitParam(dataType = "string", name = "password", value = "登录密码", required = true)
    })
    @GetMapping("/login")
    public ResultVO login(@RequestParam("username") String username, @RequestParam("password") String password) {
        return userService.checkLogin(username, password);
    }

    @ApiOperation(value = "用户注册")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "string", name = "username", value = "注册账号", required = true),
            @ApiImplicitParam(dataType = "string", name = "password", value = "注册密码", required = true)
    })
    @PostMapping("/register")
    public ResultVO register(String username, String password) {
        ResultVO user = userService.userRegister(username, password);
        return user;
    }
}

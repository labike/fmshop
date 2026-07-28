package com.mall.service;


import com.mall.vo.ResultVO;

public interface UserService {
    public ResultVO checkLogin(String username, String password);

    public ResultVO userRegister(String username, String password);
}

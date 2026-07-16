package com.mall.service.impl;

import com.mall.dao.UserDAO;
import com.mall.entity.User;
import com.mall.service.UserService;
import com.mall.vo.ResultVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserDAO userDAO;

    @Override
    public ResultVO checkLogin(String username, String password) {
        User user = userDAO.queryUserByName(username);
        if (user == null) {
            return new ResultVO(10001, "用户名不存在", null);
        } else {
            if (user.getPassword().equals(password)) {
                return new ResultVO(10000, "登录成功", user);
            } else {
                return new ResultVO(10001, "用户名或密码错误", null);
            }
        }
    }
}

package com.mall.service.impl;

import com.mall.dao.UserDAO;
import com.mall.entity.User;
import com.mall.service.UserService;
import com.mall.utils.MD5Utils;
import com.mall.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDAO userDAO;

    @Override
    public ResultVO checkLogin(String username, String password) {
        /*
        * 1. 查询用户
        * */
        User user = userDAO.queryUserByName(username);
        if (user == null) {
            return new ResultVO(10001, "用户名不存在", null);
        } else {
            String md5Pwd = MD5Utils.md5(password);
            if (user.getPassword().equals(md5Pwd)) {
                return new ResultVO(10000, "登录成功", user);
            } else {
                return new ResultVO(10001, "用户名或密码错误", null);
            }
        }
    }

    @Transactional
    public ResultVO userRegister(String username, String password) {
        // 变成事务
        /*
        * 1. 根据用户名查询是否被注册
        * 2. 注册
        * */
        synchronized (this) {
            User user = userDAO.queryUserByName(username);
            if (user == null) {
                String md5Pwd = MD5Utils.md5(password);
                user = new User();
                user.setUsername(username);
                user.setPassword(md5Pwd);
                user.setUserRegtime(new Date());
                user.setUserModtime(new Date());
                user.setUserImg("");
                int result = userDAO.insertUser(user);
                if (result > 0) {
                    return new ResultVO(10000, "用户注册成功", null);
                } else {
                    return new ResultVO(10001, "用户注册失败", null);
                }
            } else {
                return new ResultVO(10001, "用户名已存在", null);
            }
        }
    }
}

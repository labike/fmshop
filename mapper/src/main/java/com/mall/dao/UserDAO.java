package com.mall.dao;

import com.mall.entity.User;

public interface UserDAO {
    public User queryUserByName(String username);
}

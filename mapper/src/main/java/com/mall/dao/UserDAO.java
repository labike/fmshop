package com.mall.dao;

import com.mall.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDAO {
    public User queryUserByName(String username);

    public int insertUser(User user);
}

package dao;

import com.mall.ApiApplication;
import com.mall.dao.UserDAO;
import com.mall.entity.User;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApiApplication.class)
public class UserDAOTest {
    @Resource
    private UserDAO userDAO;

    @Test
    public void queryUserByName() {
        User u = userDAO.queryUserByName("express");
        System.out.println(u);
    }
}
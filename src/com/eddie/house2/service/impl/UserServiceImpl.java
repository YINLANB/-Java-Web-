package com.eddie.house2.service.impl;

import com.eddie.house2.bean.User;
import com.eddie.house2.dao.UserDao;
import com.eddie.house2.dao.impl.UserDaoImpl;
import com.eddie.house2.service.UserService;

/**
 * @author Eddie
 * @datetime 23/12/27 12:24
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */
public class UserServiceImpl implements UserService {
    private UserDao userDao=new UserDaoImpl();
    @Override
    public User queryUserByUsernameAndPwd(User user) {
        return userDao.queryUserByUsernameAndPwd(user);
    }

    @Override
    public User checkUsername(User user) {
        return userDao.checkUsername(user);
    }

    @Override
    public void addUser(User user) {
        userDao.addUser(user);
    }
}

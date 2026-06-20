package com.eddie.house2.dao.impl;

import com.eddie.house2.bean.User;
import com.eddie.house2.dao.UserDao;

/**
 * @author Eddie
 * @datetime 23/12/27 12:26
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */
public class UserDaoImpl extends BaseDao<User> implements UserDao {
    @Override
    public User queryUserByUsernameAndPwd(User user) {
        String sql = "select id,username,pwd from user where username=? and pwd=?";
        return querySingle(sql, User.class, user.getUsername(), user.getPwd());
    }

    @Override
    public User checkUsername(User user) {
        String sql = "select id,username,pwd from user where username=?";
        return querySingle(sql, User.class, user.getUsername());
    }

    @Override
    public void addUser(User user) {
        String sql = "insert into user values(null,?,?)";
        dml(sql, user.getUsername(), user.getPwd());
    }
}

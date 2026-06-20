package com.eddie.house2.service;

import com.eddie.house2.bean.User;

/**
 * @author Eddie
 * @datetime 23/12/27 12:23
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */
public interface UserService {
 public User queryUserByUsernameAndPwd(User user);

    User checkUsername(User user);

    void addUser(User user);
}

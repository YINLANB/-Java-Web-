package com.eddie.house2.servlet; /**
 * @author Eddie
 * @datetime 23/12/27 12:14
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */

import com.eddie.house2.bean.MyTime;
import com.eddie.house2.bean.User;
import com.eddie.house2.service.UserService;
import com.eddie.house2.service.impl.UserServiceImpl;
import com.eddie.house2.utils.WebUtils;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.Calendar;

import static com.google.code.kaptcha.Constants.KAPTCHA_SESSION_KEY;

@WebServlet(name = "UserServlet", value = "/UserServlet")
public class UserServlet extends BaseServlet {
    private UserService userService = new UserServiceImpl();

    protected void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = WebUtils.copyParamToBean(request.getParameterMap(), new User());
        String token = (String) request.getSession().getAttribute(KAPTCHA_SESSION_KEY);
        request.getSession().removeAttribute(KAPTCHA_SESSION_KEY);
        if (token != null && token.equalsIgnoreCase(request.getParameter("code"))) {
            User dbUser = userService.queryUserByUsernameAndPwd(user);
            if (dbUser == null) {
                // 登录失败，用户名/密码不正确
                request.setAttribute("error", "用户名/密码错误 ！");
                request.getRequestDispatcher("/pages/login.jsp").forward(request, response);
            } else {
                //正确登录
                Calendar calendar = Calendar.getInstance();
                Integer year = calendar.get(Calendar.YEAR);
                Integer month = calendar.get(Calendar.MONTH) + 1;
                MyTime myTime = new MyTime(year, month);

                request.getSession().setAttribute("user", dbUser);
                request.getSession().setAttribute("time", myTime);
                response.sendRedirect("pages/main.jsp");
            }
        } else {
            request.setAttribute("error", "验证码错误 ！");
            request.getRequestDispatcher("/pages/login.jsp").forward(request, response);
        }
    }

    protected void logout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = WebUtils.parseInt(request.getParameter("id"),-1);
        request.getSession().invalidate();
        response.sendRedirect("index.jsp");
    }

    protected void register(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = WebUtils.copyParamToBean(request.getParameterMap(), new User());
        String token = (String) request.getSession().getAttribute(KAPTCHA_SESSION_KEY);
        request.getSession().removeAttribute(KAPTCHA_SESSION_KEY);
        if (token != null && token.equalsIgnoreCase(request.getParameter("code"))) {
            User dbUser = userService.checkUsername(user);
            if (dbUser == null) {
                // 用户名可用,正常注册，插入数据库
                userService.addUser(user);

                Calendar calendar = Calendar.getInstance();
                Integer year = calendar.get(Calendar.YEAR);
                Integer month = calendar.get(Calendar.MONTH) + 1;
                MyTime myTime = new MyTime(year, month);

                request.getSession().setAttribute("user", dbUser);
                request.getSession().setAttribute("time", myTime);
                request.getRequestDispatcher("/pages/main.jsp").forward(request, response);
            } else {
                //用户名已被占用，注册失败
                request.setAttribute("error", "用户名已被占用，注册失败 ！");
                request.getRequestDispatcher("/pages/register.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("error", "验证码错误 ！");
            request.getRequestDispatcher("/pages/register.jsp").forward(request, response);
        }
    }
}

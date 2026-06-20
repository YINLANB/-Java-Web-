<%--
  User:       Eddie
  DateTime:   23/12/27 11:37
  我的B站账号: Eddie同学
  我的微信:   【eddievv95】
  
  ======================================================================================
  ！！！凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦！！！
  ======================================================================================
  
  页面作用：
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh_CN">
<head>
    <%@include file="/pages/common/header.jsp" %>
    <link rel="stylesheet" href="static/css/login.css">
    <title>登录房屋管理系统</title>
    <script>
        function login() {
            var username = $("#username").val();
            var pwd = $("#pwd").val();
            var code = $("#code").val();
            if (username == "") {
                $("#error").html("用户名不能为空 !")
                return false;
            }
            if (pwd == "") {
                $("#error").html("密码不能为空 !")
                return false;
            }
            if (code == "") {
                $("#error").html("验证码不能为空 ！")
                return false;
            }
        }

        function register() {
            location.href = "pages/register.jsp";
        }
    </script>
</head>
<body>

<form action="UserServlet" method="post" onsubmit="return login()">
    <div>登 录</div>
    <input type="hidden" name="action" value="login">
    <input type="text" class="input" name="username" id="username" placeholder="用户名"/>
    <input type="password" class="input" name="pwd" id="pwd" placeholder="密码"/>
    <input type="text" class="input" name="code" style="width: 374px;height: 70px;font-size: 35px;" id="code"
           placeholder="验证码"/>
    <img id="code_img" src="Kaptcha.jpg" style="width: 110px;height: 50px;"><br/><br/>
    <input type="submit" class="btn" value="登   录"/>&nbsp;&nbsp;&nbsp;&nbsp;
    <input type="button" class="btn" value="去 注 册" onclick="register()"/>
    <div id="error">${error}</div>
</form>

<script type="text/javascript">
    $(function () {
        $("#code_img").click(function () {
            this.src = "${basePath}Kaptcha.jpg?d=" + new Date();
        });
    });
</script>
</body>
</html>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String basePath = request.getScheme()
            + "://" + request.getServerName() + ":" + request.getServerPort()
            + request.getContextPath() + "/";
    pageContext.setAttribute("basePath", basePath);
%>
<base href="<%=basePath%>">
<meta charset="UTF-8">
<link rel="shortcut icon" href="static/image/headimg.jpg"/>
<link rel="stylesheet" href="static/css/common.css"/>
<script src="static/js/jquery-3.6.3.js"></script>


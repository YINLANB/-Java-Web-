<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html lang="zh_CN">
<head>
    <%@include file="/pages/common/header.jsp" %>
    <link rel="stylesheet" href="static/css/show.css">
    <title>${time.year}年${time.month}月收租情况展示与查询</title>
</head>
<body>
<div>${time.year}年${time.month}月收租表</div>
<table>
    <tr>
        <th>id</th>
        <th>房租</th>
        <th>水费</th>
        <th>电费</th>
        <th colspan="2">操作</th>
    </tr>

    <c:forEach items="${list}" var="item">
        <tr>
            <td>${item.id}</td>
            <td>${item.rent}</td>
            <td>${item.waterFee}</td>
            <td>${item.powerFee}</td>
            <td class="btn" onclick="update('${item.id}')">修改</td>
            <td class="btn" onclick="deleteById('${item.id}')">删除</td>
        </tr>
    </c:forEach>
</table>
<center>
    <a href="pages/main.jsp">返回功能页</a>
</center>
<script>
    function update(id) {
        location.href = "RecordServlet?action=queryById&id="+id+"&readYear=${time.year}&readMonth=${time.month}";
    }
    function deleteById(id) {
        location.href = "RecordServlet?action=delete&id="+id+"&readYear=${time.year}&readMonth=${time.month}";
    }
</script>
</body>
</html>


<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head lang="zh_CN">
    <%@include file="/pages/common/header.jsp" %>
    <link rel="stylesheet" href="static/css/add.css"/>

    <title>水电表登记</title>
</head>
<body>
<div>${param.addYear}年${param.addMonth}月水电表登记</div>
<form action="RecordServlet?action=add" method="post" onsubmit="return allFilled()">
    <input type="hidden" name="addYear" value="${param.addYear}"/>
    <input type="hidden" name="addMonth" value="${param.addMonth}"/>
    <table>
        <tr>
            <th>id</th>
            <th>房租</th>
            <th>水费</th>
            <th>电费</th>
        </tr>
        <c:forEach begin="1" end="6" var="i">
            <tr>
                <td>${i}</td>
                <td><input type="text" name="rent${i}"/></td>
                <td><input type="text" name="waterFee${i}"/></td>
                <td><input type="text" name="powerFee${i}"/></td>
            </tr>
        </c:forEach>
    </table>
    <center>
        <input type="submit" value="确   定" class="btn"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <input type="button" value="返   回" class="btn" onclick="back()"/>
    </center>
</form>
<script>
    function back() {
        location.href = "pages/main.jsp";
    }

    function allFilled() {
        var objs = document.getElementsByTagName("input");
        for (var i = 0; i < objs.length; i++) {
            if (objs[i].value == "") {
                alert("所有数据都不能为空！");
                return false;
            }
        }
        return true;
    }
</script>
</body>
</html>

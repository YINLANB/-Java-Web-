<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="zh_CN">
<head>
    <%@include file="/pages/common/header.jsp" %>
    <link rel="stylesheet" href="static/css/update.css">
    <title>收租信息修改</title>
</head>
<body>
<div>${time.year}年${time.month}月 id为${record.id}房间 收租信息修改</div>
<form action="RecordServlet?action=update" method="post">
    <input type="hidden" name="readYear" value="${time.getYear()}">
    <input type="hidden" name="readMonth" value="${time.getMonth()}">
    <input type="hidden" name="id" value="${record.id}">
    <table>
        <tr>
            <th>id</th>
            <th>房租</th>
            <th>水费</th>
            <th>电费</th>
        </tr>
        <tr>
            <td>${record.id}</td>
            <td><input type="text" name="rent" value="${record.rent}"/></td>
            <td><input type="text" name="waterFee" value="${record.waterFee}"></td>
            <td><input type="text" name="powerFee" value="${record.powerFee}"></td>
        </tr>
    </table>
    <center>
        <input type="submit" value="确   认" class="btn"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <input type="button" value="返   回" class="btn" onclick="back()"/>
    </center>
    <div id="error">${error}</div>
</form>
<script>
    function back(){
        location.href="pages/main.jsp";
    }
</script>
</body>
</html>
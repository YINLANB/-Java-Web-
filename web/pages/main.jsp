<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="zh_CN">
<head>
    <%@include file="/pages/common/header.jsp" %>
    <link rel="stylesheet" href="static/css/main.css"/>
    <title>主要功能页面</title>

</head>
<body>
<table>
    <tr>
        <td colspan="2">
            <div>欢迎${user.username}来到功能界面</div>
        </td>
    </tr>
    <tr>
        <td><input type="button" value="登  记" onclick="add()"/></td>
        <td>
            <select id="addYear">
                <option value="2024" selected="selected">2024</option>
            </select>
            年
            <select id="addMonth">
                <option value="1" selected="selected">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="4">4</option>
                <option value="5">5</option>
                <option value="6">6</option>
                <option value="7">7</option>
                <option value="8">8</option>
                <option value="9">9</option>
                <option value="10">10</option>
                <option value="11">11</option>
                <option value="12">12</option>
            </select>
            月水电表
        </td>
    </tr>
    <tr>
        <td><input type="button" value="查  看" onclick="read()"/></td>
        <td>
            <select id="readYear">
                <option value="2023" selected="selected">2023</option>
                <option value="2024">2024</option>
            </select>
            年
            <select id="readMonth">
                <option value="1">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="4">4</option>
                <option value="5">5</option>
                <option value="6">6</option>
                <option value="7">7</option>
                <option value="8">8</option>
                <option value="9">9</option>
                <option value="10">10</option>
                <option value="11">11</option>
                <option value="12" selected="selected">12</option>
            </select>
            月收租表
        </td>
    </tr>
    <tr>
        <td colspan="2">
            <input type="button" value="返   回" onclick="back()"/>
        </td>
    </tr>
</table>
<script>
    function add() {
        let addYear = document.getElementById("addYear").value;
        let addMonth = document.getElementById("addMonth").value;
        location.href = "pages/add.jsp?addYear=" + addYear + "&addMonth=" + addMonth;
    }

    function read() {
        let readYear = document.getElementById("readYear").value;
        let readMonth = document.getElementById("readMonth").value;
        window.location.href = "RecordServlet?action=list&readYear=" + readYear + "&readMonth=" + readMonth;
    }


    function back() {
        location.href = "UserServlet?action=logout";
    }
</script>
</body>
</html>

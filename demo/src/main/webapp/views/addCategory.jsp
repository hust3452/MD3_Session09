<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/07
  Time: 21:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="<%=request.getContextPath()%>/categoriesController/create" method="post">
    <label for="cateName">Catalog Name</label>
    <input type="text" id="cateName" name="cateName"><br>
    <label>Description</label>
    <input type="text" id="description" name="description"><br>
    <input type="submit" value="Create">
</form>
</body>
</html>

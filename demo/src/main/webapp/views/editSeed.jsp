<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/08
  Time: 17:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="<%=request.getContextPath()%>/seedController/seed/edit/${seed.seedId}" method="post">
    <label for="seedName">Seed Name</label>
    <input type="text" id="seedName" name="seedName" value="${seed.seedName}"><br>
    <label for="seedQuatity">Seed Quatity</label>
    <input type="text" id="seedQuatity" name="seedQuatity" value="${seed.seedQuatity}"><br>
    <label for="category">Category Id</label>
    <input type="text" id="category" name="category.cateId" value="${seed.category.cateId}"><br>
    <input type="submit" value="Create">
</form>
</body>
</html>

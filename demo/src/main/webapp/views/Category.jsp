<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/07
  Time: 21:54
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Category</title>
</head>
<body>
<table>
    <thead>
    <tr>
        <th>No</th>
        <th>Catalog ID</th>
        <th>Catalog Name</th>
        <th>Catalog Description</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach items="${categories}" varStatus="loop" var="catalog">
        <tr>
            <td>${loop.index+1}</td>
            <td>${catalog.cateId}</td>
            <td>${catalog.cateName}</td>
            <td>${catalog.description}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<a href="<%=request.getContextPath()%>/categoriesController/initCreate">Add New Catalog</a>

</body>
</html>

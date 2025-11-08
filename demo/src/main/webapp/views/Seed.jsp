<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/08
  Time: 9:58
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Seed</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }

        thead {
            background-color: #f2f2f2;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: center;
        }

        th {
            background-color: #4CAF50;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f9f9f9;
        }

        tr:hover {
            background-color: #e6f7ff;
        }

        a {
            text-decoration: none;
            color: #007bff;
            margin: 0 5px;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<h1>DANH SÁCH THÔNG TIN</h1>

<form action="<%=request.getContextPath()%>/seedController/findAllSeed" method="get" class="mb-3">
    <div class="form-group">
        <input type="text" class="form-control" name="searchName" placeholder="Search By Name" value="${searchName}">
    </div>
    <button type="submit" class="btn btn-primary">Search</button>
</form>

<table>
    <thead>
    <tr>
        <th>No</th>
        <th>Seed ID</th>
        <th>Seed Name</th>
        <th>Seed Quatity</th>
        <th>Category</th>
        <th>Action</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach items="${seeds}" varStatus="loop" var="seed">
        <tr>
            <td>${loop.index+1}</td>
            <td>${seed.seedId}</td>
            <td>${seed.seedName}</td>
            <td>${seed.seedQuatity}</td>
            <td>${seed.category.cateName}</td>
            <td>
                <a href="<%=request.getContextPath()%>/seedController/seed/edit/${seed.seedId}">Edit</a>
                <a href="<%=request.getContextPath()%>/seedController/seed/delete/${seed.seedId}">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<div>
    <c:forEach items="${listPages}" var="page">
        <a href="<%=request.getContextPath()%>/seedController/findAllSeed?page=${page}&searchName=${searchName}"">${page}</a>
    </c:forEach>
</div>
<div>
    <a href="<%=request.getContextPath()%>/seedController/initCreateSeed">Add New Catalog</a>
</div>

</body>
</html>

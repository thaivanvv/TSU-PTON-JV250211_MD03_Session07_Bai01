<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 19/08/2025
  Time: 11:02 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Products</title>
</head>
<body>
<h1>List Product}</h1>
<a href="/products/add" type="button">Add Product</a>
<form method="post" action="products">
    <!-- Bộ lọc danh mục -->
    <label for="category">Danh mục:</label>
    <select name="categoryId">
        <option value="">Category ID</option>
        <c:forEach var="cate" items="${categories}">
            <option value="${cate.categoryId}" <c:if test="${product.categoryId == cate.categoryId}">selected</c:if>>
                    ${cate.categoryName}</option>
        </c:forEach>
    </select>

    <!-- Bộ lọc tên sản phẩm -->
    <label for="searchName">Tên sản phẩm:</label>
    <input type="text" id="searchName" name="searchName"
           value="${searchName}" placeholder="Nhập tên sản phẩm..."/>

    <!-- Bộ lọc sắp xếp -->
    <label for="sort">Sắp xếp:</label>
    <select name="sortOrder" id="sort">
        <option value="asc" selected="${sortOrder == 'asc'}">Giá tăng dần</option>
        <option value="desc" selected="${sortOrder == 'desc'}">Giá giảm dần</option>
    </select>

    <button type="submit">Lọc</button>
</form>
<table border="1">
    <thead>
    <tr>
        <td>ID</td>
        <td>Name</td>
        <td>Description</td>
        <td>price</td>
        <td>Category</td>
        <td>Active</td>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="product" items="${products}" varStatus="loop">
        <tr>
            <td>${loop.index + 1}</td>
            <td>${product.productName}</td>
            <td>${product.description}</td>
            <td>${product.price}</td>
            <td>${product.categoryId}</td>
            <td>
                <a href="/products/edit/${product.productId}" type="button">Edit</a>
                <a href="/products/delete/${product.productId}" type="button" onclick="confirm('Are you ready to delete?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>

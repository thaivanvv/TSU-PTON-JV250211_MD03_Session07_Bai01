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
    <title>List Categories</title>
  </head>
  <body>
    <h1>List Categories</h1>
    <a href="/categories/add" type="button">Add category</a>
    <table border="1">
      <thead>
        <tr>
          <td>ID</td>
          <td>Name</td>
          <td>Description</td>
          <td>Status</td>
          <td>Active</td>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="category" items="${categories}" varStatus="loop">
            <tr>
                <td>${loop.index + 1}</td>
                <td>${category.categoryName}</td>
                <td>${category.categoryDescription}</td>
                <td>${category.categoryStatus ? 'Hoạt động' : 'Không'}</td>
                <td>
                  <a href="/categories/edit/${category.categoryId}" type="button">Edit</a>
                  <a href="/categories/delete/${category.categoryId}" type="button" onclick="confirm('Are you ready to delete?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
      </tbody>
    </table>
  </body>
</html>

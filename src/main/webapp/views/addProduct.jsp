<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 19/08/2025
  Time: 11:09 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add category</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h2 {
            text-align: center;
            color: #333;
        }
        form {
            background: #fff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            max-width: 600px;
            margin: 0 auto;
        }
        label {
            display: block;
            margin: 10px 0 5px;
        }
        input[type="text"],
        input[type="number"],
        textarea {
            width: 100%;
            padding: 10px;
            margin: 5px 0 20px;
            border: 1px solid #ccc;
            border-radius: 4px;
            font-size: 16px;
        }
        button {
            width: 100%;
            padding: 10px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        button:hover {
            background-color: #0056b3;
        }
        .error {
            color: red;
            text-align: center;
            margin-top: 10px;
        }
    </style>
</head>
<body>
<form action="/products/add" method="post">
    <label for="productName">Name: </label>
    <input type="text" name="productName" required>

    <label for="description">Description: </label>
    <input type="text" name="description" required>

    <label for="priee">Price: </label>
    <input type="number" name="price" required>

    <select name="categoryId">
        <option value="">Category ID</option>
        <c:forEach var="cate" items="${categories}">
            <option value="${cate.categoryId}" <c:if test="${product.categoryId == cate.categoryId}">selected</c:if>>
                    ${cate.categoryName}</option>
        </c:forEach>
    </select>
    <button type="submit">Submit</button>
</form>
</body>
</html>
a
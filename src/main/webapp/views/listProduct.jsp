<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Danh sách sản phẩm</title>
</head>
<body>
<h2>Danh sách sản phẩm</h2>
<a href="/products/create">Thêm sản phẩm mới</a>
<br> <br>
<form action="/products" method="get">
    <input type="text" name="keyword" placeholder="Tìm kiếm theo tên..." />
    <button type="submit">Tìm</button>
</form>

<table border="1" cellpadding="5" cellspacing="0">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên sản phẩm</th>
        <th>Giá</th>
        <th>Số lượng</th>
        <th>Mô tả</th>
        <th>Trạng thái</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="p" items="${product}">
        <tr>
            <td>${p.id}</td>
            <td>${p.productName}</td>
            <td>${p.price}</td>
            <td>${p.quantity}</td>
            <td>${p.description}</td>
            <td><c:choose>
                <c:when test="${p.active}">Còn bán</c:when>
                <c:otherwise>Ngưng bán</c:otherwise>
            </c:choose></td>
            <td>
                <a href="/products/edit/${p.id}">Sửa</a> |
                <a href="/products/delete/${p.id}" onclick="return confirm('Xóa sản phẩm này?')">Xóa</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<!-- Phân trang -->
<div>
    <c:forEach begin="1" end="${totalPage}" var="i">
        <a href="/products?page=${i}">${i}</a>
    </c:forEach>
</div>

</body>
</html>

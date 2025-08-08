<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Thêm sản phẩm</title>
</head>
<style>
    .error {
        color: red;
    }
</style>
<body>
<h2>Thêm sản phẩm mới</h2>

<form:form method="post" modelAttribute="product" action="/products/save">
    Tên sản phẩm:
    <form:input path="productName"/>
    <form:errors path="productName" cssClass="error"/><br/>

    Giá:
    <form:input path="price"/>
    <form:errors path="price" cssClass="error"/><br/>

    Số lượng:
    <form:input path="quantity"/>
    <form:errors path="quantity" cssClass="error"/><br/>

    Mô tả:
    <form:textarea path="description"/>
    <form:errors path="description" cssClass="error"/><br/>

    Trạng thái:
    <form:radiobutton path="active" value="true"/> Còn bán
    <form:radiobutton path="active" value="false"/> Ngưng bán
    <form:errors path="active" cssClass="error"/><br/>

    <input type="submit" value="Thêm mới"/>
</form:form>

<a href="/products">Quay lại danh sách</a>
</body>
</html>

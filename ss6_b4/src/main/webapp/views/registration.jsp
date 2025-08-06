<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng ký người dùng</title>
</head>
<body>
<h2>Form đăng ký</h2>
<form action="register" method="post">
    <div>
        <label>Tên người dùng:</label>
        <input type="text" name="username" value="${user.username}">
        <c:if test="${not empty usernameError}">
            <span>${usernameError}</span>
        </c:if>
    </div>
    <div>
        <label>Email:</label>
        <input type="email" name="email" value="${user.email}">
        <c:if test="${not empty emailError}">
            <span>${emailError}</span>
        </c:if>
    </div>
    <div>
        <label>Số điện thoại:</label>
        <input type="tel" name="phoneNumber" value="${user.phoneNumber}">
        <c:if test="${not empty phoneError}">
            <span>${phoneError}</span>
        </c:if>
    </div>
    <button type="submit">Đăng ký</button>
</form>
</body>
</html>

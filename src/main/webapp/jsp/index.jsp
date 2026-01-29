<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome Page</title>
</head>
<body>
<h1><%= "Starting Page" %>
</h1>
<br/>
<a href="${pageContext.request.contextPath}/jsp/registration.jsp">
    Регистрация
</a>
</body>
</html>
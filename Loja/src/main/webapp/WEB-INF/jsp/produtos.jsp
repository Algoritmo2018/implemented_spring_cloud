<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Loja Online</title></head>
<body>
    <h1>Bem-vindo à Loja Online</h1>

    <h2>Dispositivos Alpha</h2>
    <ul>
        <c:forEach items="${produtosAlpha}" var="produto">
            <li>${produto}</li>
        </c:forEach>
    </ul>

    <h2>Dispositivos Beta</h2>
    <ul>
        <c:forEach items="${produtosBeta}" var="produto">
            <li>${produto}</li>
        </c:forEach>
    </ul>
</body>
</html>
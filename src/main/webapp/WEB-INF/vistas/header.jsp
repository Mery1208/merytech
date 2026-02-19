<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="es">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>MeryTech - Tienda Online</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        </head>

        <body>

            <nav class="navbar">
                <a href="${pageContext.request.contextPath}/Home" class="navbar-brand">
                    <img src="${pageContext.request.contextPath}/imagen/logo/logo.png" alt="MeryTech"
                        style="height:44px; width:auto; vertical-align:middle;"
                        onerror="this.style.display='none'; this.nextElementSibling.style.display='inline';">
                    <span style="display:none;">Mery<span style="color:var(--primary-light);">Tech</span></span>
                </a>
                <ul class="navbar-nav">
                    <li><a href="${pageContext.request.contextPath}/Home">Inicio</a></li>
                    <c:choose>
                        <c:when test="${not empty sessionScope.usuarioLogado}">
                            <li class="nav-user">
                                <a href="${pageContext.request.contextPath}/Perfil">
                                    <img class="nav-avatar" src="${pageContext.request.contextPath}/media?tipo=avatar&nombre=${sessionScope.usuarioLogado.avatarRuta}"
                                         alt="Avatar"
                                         onerror="this.src='${pageContext.request.contextPath}/media?tipo=avatar&nombre=default.jpg'">
                                    ${sessionScope.usuarioLogado.nombre}
                                </a>
                            </li>
                            <li><a href="${pageContext.request.contextPath}/MisPedidos">Mis Pedidos</a></li>
                            <li><a href="${pageContext.request.contextPath}/Carrito">Carrito</a></li>
                            <li><a href="${pageContext.request.contextPath}/Logout" class="btn-nav-primary">Salir</a>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li><a href="${pageContext.request.contextPath}/Carrito">Carrito</a></li>
                            <li><a href="${pageContext.request.contextPath}/Login">Entrar</a></li>
                            <li><a href="${pageContext.request.contextPath}/Registro"
                                    class="btn-nav-primary">Registrarse</a></li>
                        </c:otherwise>
                    </c:choose>
                </ul>
            </nav>
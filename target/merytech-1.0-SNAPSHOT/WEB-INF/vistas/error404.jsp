<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
    <jsp:include page="/WEB-INF/vistas/header.jsp" />
    <div class="main-content">
        <div class="error-page fade-in">
            <div class="error-code">404</div>
            <h2>Pagina no encontrada</h2>
            <p>La pagina que buscas no existe o ha sido movida.</p>
            <a href="${pageContext.request.contextPath}/Home" class="btn btn-primary">Volver al inicio</a>
        </div>
    </div>
    <jsp:include page="/WEB-INF/vistas/footer.jsp" />
<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
    <jsp:include page="/WEB-INF/vistas/header.jsp" />
    <div class="main-content">
        <div class="error-page fade-in">
            <div class="error-code">500</div>
            <h2>Error interno del servidor</h2>
            <p>Ha ocurrido un error inesperado. Por favor, intentalo de nuevo.</p>
            <a href="${pageContext.request.contextPath}/Home" class="btn btn-primary">Volver al inicio</a>
        </div>
    </div>
    <jsp:include page="/WEB-INF/vistas/footer.jsp" />
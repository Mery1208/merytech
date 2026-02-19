<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <jsp:include page="header.jsp" />

        <div class="main-content">
            <div class="auth-container fade-in">
                <div class="auth-header">
                    <div class="auth-logo">Mery<span>Tech</span></div>
                    <h2>Iniciar sesion</h2>
                    <p>Accede a tu cuenta para gestionar tus pedidos</p>
                </div>

                <c:if test="${param.registrado eq 'ok'}">
                    <div class="alert alert-success">Registro completado. Ya puedes entrar.</div>
                </c:if>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <form action="${pageContext.request.contextPath}/Login" method="post">
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" class="form-control" placeholder="tu@email.com" required
                            autofocus>
                    </div>
                    <div class="form-group">
                        <label>Contrasena</label>
                        <input type="password" name="password" class="form-control" placeholder="••••••••" required>
                    </div>
                    <button type="submit" class="btn btn-primary btn-full mt-2">Entrar</button>
                </form>

                <p class="text-center mt-2 text-muted">
                    No tienes cuenta?
                    <a href="${pageContext.request.contextPath}/Registro">Registrate gratis</a>
                </p>

                <div class="alert alert-info mt-2" style="font-size:0.8rem;">
                    <strong>Usuario registrado:</strong> usuario@merytech.com / test123 &nbsp;|&nbsp;
                    <strong>Invitado:</strong> navega sin cuenta y añade al carrito
                </div>
            </div>
        </div>

        <jsp:include page="footer.jsp" />
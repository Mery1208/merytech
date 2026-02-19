<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <jsp:include page="header.jsp" />

        <div class="main-content">
            <div class="auth-container fade-in" style="max-width:680px;">
                <div class="auth-header">
                    <div class="auth-logo">Mery<span>Tech</span></div>
                    <h2>Crear cuenta</h2>
                    <p>Unete y disfruta de las mejores ofertas</p>
                </div>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <form action="${pageContext.request.contextPath}/Registro" method="post" enctype="multipart/form-data"
                    id="formRegistro">
                    <div style="display:grid; grid-template-columns:1fr 1fr; gap:1rem;">
                        <div class="form-group">
                            <label>Nombre *</label>
                            <input type="text" name="nombre" class="form-control" required maxlength="20">
                        </div>
                        <div class="form-group">
                            <label>Apellidos *</label>
                            <input type="text" name="apellidos" class="form-control" required maxlength="30">
                        </div>
                        <div class="form-group">
                            <label>Email *</label>
                            <input type="email" name="email" id="email" class="form-control" required maxlength="50">
                            <small id="emailMsg" style="font-size:0.8rem;"></small>
                        </div>
                        <div class="form-group">
                            <label>NIF *</label>
                            <div class="d-flex gap-1">
                                <input type="text" id="nifNumeros" class="form-control" placeholder="12345678"
                                    maxlength="8" style="width:120px;" oninput="calcularLetraNIF()">
                                <input type="text" name="nif" id="nif" class="form-control" placeholder="NIF completo"
                                    maxlength="9" required>
                            </div>
                            <small id="nifMsg" style="font-size:0.8rem; color:var(--primary);"></small>
                        </div>
                        <div class="form-group">
                            <label>Contrasena *</label>
                            <input type="password" name="password" id="password" class="form-control" required
                                minlength="6">
                        </div>
                        <div class="form-group">
                            <label>Repetir contrasena *</label>
                            <input type="password" name="repitePassword" id="repitePassword" class="form-control"
                                required>
                            <small id="passMsg" style="font-size:0.8rem;"></small>
                        </div>
                        <div class="form-group">
                            <label>Telefono</label>
                            <input type="tel" name="telefono" class="form-control" maxlength="9"
                                placeholder="600000000">
                        </div>
                        <div class="form-group">
                            <label>Direccion *</label>
                            <input type="text" name="direccion" class="form-control" required maxlength="40">
                        </div>
                        <div class="form-group">
                            <label>Codigo Postal *</label>
                            <input type="text" name="codigoPostal" class="form-control" required maxlength="5"
                                pattern="[0-9]{5}">
                        </div>
                        <div class="form-group">
                            <label>Localidad *</label>
                            <input type="text" name="localidad" class="form-control" required maxlength="40">
                        </div>
                        <div class="form-group">
                            <label>Provincia *</label>
                            <input type="text" name="provincia" class="form-control" required maxlength="30">
                        </div>
                        <div class="form-group">
                            <label>Avatar (opcional)</label>
                            <input type="file" name="avatar" class="form-control" accept="image/*">
                        </div>
                    </div>

                    <button type="submit" class="btn btn-primary btn-full mt-2" id="btnRegistro">Crear cuenta</button>
                </form>

                <p class="text-center mt-2 text-muted">
                    Ya tienes cuenta? <a href="${pageContext.request.contextPath}/Login">Inicia sesion</a>
                </p>
            </div>
        </div>

        <script src="${pageContext.request.contextPath}/js/registro.js"></script>
        <jsp:include page="footer.jsp" />
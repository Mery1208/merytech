<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <jsp:include page="header.jsp" />

        <div class="main-content">
            <h2 class="page-title">Mi Perfil</h2>

            <div class="perfil-container">
                <!-- Sidebar -->
                <div class="perfil-sidebar fade-in">
                    <img class="perfil-avatar"
                        src="${pageContext.request.contextPath}/media?tipo=avatar&nombre=${sessionScope.usuarioLogado.avatarRuta}"
                        alt="Avatar"
                        onerror="this.src='${pageContext.request.contextPath}/media?tipo=avatar&nombre=default.jpg'">
                    <div class="perfil-nombre">${sessionScope.usuarioLogado.nombre}
                        ${sessionScope.usuarioLogado.apellidos}</div>
                    <div class="perfil-email">${sessionScope.usuarioLogado.email}</div>
                    <div style="margin-top:1.5rem;">
                        <a href="${pageContext.request.contextPath}/MisPedidos"
                            class="btn btn-outline btn-full btn-sm">Mis Pedidos</a>
                    </div>
                </div>

                <!-- Formularios -->
                <div class="perfil-main fade-in">
                    <div class="perfil-tabs">
                        <button class="tab-btn active" onclick="mostrarTab('datos', this)">Datos personales</button>
                        <button class="tab-btn" onclick="mostrarTab('password', this)">Cambiar contrasena</button>
                    </div>

                    <!-- Tab: Datos -->
                    <div id="tab-datos">
                        <c:if test="${not empty exito}">
                            <div class="alert alert-success">${exito}</div>
                        </c:if>
                        <form action="${pageContext.request.contextPath}/Perfil" method="post"
                            enctype="multipart/form-data">
                            <input type="hidden" name="accion" value="datos">
                            <div style="display:grid; grid-template-columns:1fr 1fr; gap:1rem;">
                                <div class="form-group">
                                    <label>Nombre</label>
                                    <input type="text" name="nombre" class="form-control"
                                        value="${sessionScope.usuarioLogado.nombre}" required maxlength="20">
                                </div>
                                <div class="form-group">
                                    <label>Apellidos</label>
                                    <input type="text" name="apellidos" class="form-control"
                                        value="${sessionScope.usuarioLogado.apellidos}" required maxlength="30">
                                </div>
                                <div class="form-group">
                                    <label>Email (no editable)</label>
                                    <input type="email" class="form-control" value="${sessionScope.usuarioLogado.email}"
                                        disabled>
                                </div>
                                <div class="form-group">
                                    <label>NIF (no editable)</label>
                                    <input type="text" class="form-control" value="${sessionScope.usuarioLogado.nif}"
                                        disabled>
                                </div>
                                <div class="form-group">
                                    <label>Telefono</label>
                                    <input type="tel" name="telefono" class="form-control"
                                        value="${sessionScope.usuarioLogado.telefono}" maxlength="9">
                                </div>
                                <div class="form-group">
                                    <label>Direccion</label>
                                    <input type="text" name="direccion" class="form-control"
                                        value="${sessionScope.usuarioLogado.direccion}" required maxlength="40">
                                </div>
                                <div class="form-group">
                                    <label>Codigo Postal</label>
                                    <input type="text" name="codigoPostal" class="form-control"
                                        value="${sessionScope.usuarioLogado.codigoPostal}" required maxlength="5">
                                </div>
                                <div class="form-group">
                                    <label>Localidad</label>
                                    <input type="text" name="localidad" class="form-control"
                                        value="${sessionScope.usuarioLogado.localidad}" required maxlength="40">
                                </div>
                                <div class="form-group">
                                    <label>Provincia</label>
                                    <input type="text" name="provincia" class="form-control"
                                        value="${sessionScope.usuarioLogado.provincia}" required maxlength="30">
                                </div>
                                <div class="form-group">
                                    <label>Cambiar avatar</label>
                                    <input type="file" name="avatar" class="form-control" accept="image/*">
                                </div>
                            </div>
                            <button type="submit" class="btn btn-primary mt-2">Guardar cambios</button>
                        </form>
                    </div>

                    <!-- Tab: Contrasena -->
                    <div id="tab-password" style="display:none;">
                        <c:if test="${not empty errorPass}">
                            <div class="alert alert-danger">${errorPass}</div>
                        </c:if>
                        <c:if test="${not empty exitoPass}">
                            <div class="alert alert-success">${exitoPass}</div>
                        </c:if>
                        <form action="${pageContext.request.contextPath}/Perfil" method="post">
                            <input type="hidden" name="accion" value="password">
                            <div class="form-group">
                                <label>Contrasena actual</label>
                                <input type="password" name="passActual" class="form-control" required>
                            </div>
                            <div class="form-group">
                                <label>Nueva contrasena</label>
                                <input type="password" name="passNueva" class="form-control" required minlength="6">
                            </div>
                            <div class="form-group">
                                <label>Repetir nueva contrasena</label>
                                <input type="password" name="passNueva2" class="form-control" required minlength="6">
                            </div>
                            <button type="submit" class="btn btn-primary">Cambiar contrasena</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <script>
            function mostrarTab(tab, btn) {
                document.getElementById('tab-datos').style.display = 'none';
                document.getElementById('tab-password').style.display = 'none';
                document.getElementById('tab-' + tab).style.display = 'block';
                document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
                btn.classList.add('active');
            }
            <c:if test="${not empty errorPass or not empty exitoPass}">
                mostrarTab('password', document.querySelectorAll('.tab-btn')[1]);
            </c:if>
        </script>

        <jsp:include page="footer.jsp" />
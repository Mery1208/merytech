<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
            <jsp:include page="header.jsp" />

            <div class="main-content">


                <!-- Hero Banner -->
                <div class="hero fade-in">
                    <h1>Bienvenido a MeryTech</h1>
                    <p>Los mejores componentes y equipos informaticos al mejor precio</p>
                </div>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger" style="margin: 1rem 0;">
                        <strong>Error:</strong> ${error}
                    </div>
                </c:if>

                <!-- Filtros -->
                <div class="filtros-panel fade-in">
                    <h3>Filtrar productos</h3>
                    <form action="${pageContext.request.contextPath}/Home" method="get">
                        <div class="filtros-grid">
                            <div class="form-group">
                                <label>Nombre</label>
                                <input type="text" name="nombre" class="form-control" placeholder="Buscar..."
                                    value="${filtros.nombre}">
                            </div>
                            <div class="form-group">
                                <label>Marca</label>
                                <input type="text" name="marca" class="form-control" placeholder="Marca..."
                                    value="${filtros.marca}">
                            </div>
                            <div class="form-group">
                                <label>Categoria</label>
                                <select name="idCategoria" class="form-control">
                                    <option value="">Todas</option>
                                    <c:forEach var="cat" items="${listaCategorias}">
                                        <option value="${cat.idCategoria}" <c:if
                                            test="${filtros.idCategoria == cat.idCategoria}">selected</c:if>>
                                            ${cat.nombre}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label>Precio min. (EUR)</label>
                                <input type="number" name="precioMin" class="form-control" placeholder="0"
                                    value="${filtros.precioMin}" min="0">
                            </div>
                            <div class="form-group">
                                <label>Precio max. (EUR)</label>
                                <input type="number" name="precioMax" class="form-control" placeholder="9999"
                                    value="${filtros.precioMax}" min="0">
                            </div>
                            <div class="form-group">
                                <label>&nbsp;</label>
                                <div class="d-flex gap-1">
                                    <button type="submit" class="btn btn-primary">Buscar</button>
                                    <a href="${pageContext.request.contextPath}/Home"
                                        class="btn btn-secondary">Limpiar</a>
                                </div>
                            </div>
                        </div>
                    </form>
                </div>

                <!-- Resultados -->
                <c:choose>
                    <c:when test="${empty productos}">
                        <div class="text-center mt-3">
                            <p class="text-muted" style="font-size:1.1rem;">No se encontraron productos con esos
                                criterios.</p>
                            <a href="${pageContext.request.contextPath}/Home" class="btn btn-outline mt-2">Ver todos</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <p class="text-muted mb-2">${productos.size()} producto(s) encontrado(s)</p>
                        <div class="productos-grid">
                            <c:forEach var="prod" items="${productos}">
                                <div class="producto-card fade-in">
                                    <a href="${pageContext.request.contextPath}/Producto?id=${prod.idProducto}">
                                        <img class="producto-card-img"
                                            src="${pageContext.request.contextPath}/imagen/productos/${prod.categoriaPath}/${prod.imagen}.jpg"
                                            alt="${prod.nombre}"
                                            onerror="this.src='${pageContext.request.contextPath}/imagen/productos/defaulf.jpg'">
                                    </a>
                                    <div class="producto-card-body">
                                        <div class="producto-card-marca">${prod.marca}</div>
                                        <a href="${pageContext.request.contextPath}/Producto?id=${prod.idProducto}">
                                            <div class="producto-card-nombre">${prod.nombre}</div>
                                        </a>
                                        <div class="producto-card-precio">
                                            <fmt:formatNumber value="${prod.precio}" type="currency"
                                                currencySymbol="EUR" maxFractionDigits="2" />
                                            <span>IVA incl.</span>
                                        </div>
                                        <div class="producto-card-actions">
                                            <form action="${pageContext.request.contextPath}/Carrito" method="post"
                                                style="flex:1">
                                                <input type="hidden" name="accion" value="añadir">
                                                <input type="hidden" name="idProducto" value="${prod.idProducto}">
                                                <input type="hidden" name="cantidad" value="1">
                                                <button type="submit"
                                                    class="btn btn-primary btn-full btn-sm">Añadir</button>
                                            </form>
                                            <a href="${pageContext.request.contextPath}/Producto?id=${prod.idProducto}"
                                                class="btn btn-secondary btn-sm">Ver</a>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </c:otherwise>
                </c:choose>

            </div>

            <jsp:include page="footer.jsp" />
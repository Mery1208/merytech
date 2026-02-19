<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
            <jsp:include page="header.jsp" />

            <div class="main-content">
                <c:if test="${not empty producto}">
                    <div class="mb-2">
                        <a href="${pageContext.request.contextPath}/Home" class="btn btn-secondary btn-sm">Volver</a>
                    </div>

                    <div class="detalle-container fade-in">
                        <div>
                            <img class="detalle-img"
                                src="${pageContext.request.contextPath}/imagen/productos/${producto.categoriaPath}/${producto.imagen}.jpg"
                                alt="${producto.nombre}"
                                onerror="this.src='${pageContext.request.contextPath}/imagen/productos/defaulf.jpg'">
                        </div>
                        <div class="detalle-info">
                            <div class="detalle-marca">${producto.marca}</div>
                            <h1>${producto.nombre}</h1>
                            <div class="detalle-precio">
                                <fmt:formatNumber value="${producto.precio}" type="currency" currencySymbol="EUR"
                                    maxFractionDigits="2" />
                            </div>
                            <p class="detalle-desc">${producto.descripcion}</p>

                            <form action="${pageContext.request.contextPath}/Carrito" method="post">
                                <input type="hidden" name="accion" value="añadir">
                                <input type="hidden" name="idProducto" value="${producto.idProducto}">
                                <div class="d-flex gap-2 align-center mb-2">
                                    <div class="form-group" style="margin:0; width:100px;">
                                        <label>Cantidad</label>
                                        <input type="number" name="cantidad" class="form-control" value="1" min="1"
                                            max="99">
                                    </div>
                                    <div style="margin-top:1.5rem;">
                                        <button type="submit" class="btn btn-primary">Añadir al carrito</button>
                                    </div>
                                </div>
                            </form>

                            <div class="alert alert-info mt-2">
                                Envio gratuito en pedidos superiores a 50 EUR
                            </div>
                        </div>
                    </div>
                </c:if>
            </div>

            <jsp:include page="footer.jsp" />
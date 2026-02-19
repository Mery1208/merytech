<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
            <jsp:include page="header.jsp" />

            <div class="main-content">
                <h2 class="page-title">Carrito de la compra</h2>

                <c:choose>
                    <c:when test="${empty items}">
                        <div class="text-center" style="padding:4rem 0;">
                            <h3 style="margin-bottom:1rem;">Tu carrito esta vacio</h3>
                            <a href="${pageContext.request.contextPath}/Home" class="btn btn-primary">Ver productos</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <table class="carrito-table">
                            <thead>
                                <tr>
                                    <th>Producto</th>
                                    <th>Precio unit.</th>
                                    <th>Cantidad</th>
                                    <th>Subtotal</th>
                                    <th>Accion</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="item" items="${items}">
                                    <tr>
                                        <td>
                                            <div class="d-flex align-center gap-2">
                                                <img src="${pageContext.request.contextPath}/imagen/productos/${item.producto.categoriaPath}/${item.producto.imagen}.jpg"
                                                    alt="${item.producto.nombre}"
                                                    style="width:50px;height:50px;object-fit:contain;"
                                                    onerror="this.src='${pageContext.request.contextPath}/imagen/productos/defaulf.jpg'">
                                                <div>
                                                    <div style="font-weight:600;">${item.producto.nombre}</div>
                                                    <div class="text-muted" style="font-size:0.82rem;">
                                                        ${item.producto.marca}</div>
                                                </div>
                                            </div>
                                        </td>
                                        <td>
                                            <fmt:formatNumber value="${item.producto.precio}" type="currency"
                                                currencySymbol="EUR" maxFractionDigits="2" />
                                        </td>
                                        <td>
                                            <div class="qty-control">
                                                <span class="qty-display">${item.cantidad}</span>
                                            </div>
                                        </td>
                                        <td style="font-weight:700; color:var(--primary);">
                                            <fmt:formatNumber value="${item.subtotal}" type="currency"
                                                currencySymbol="EUR" maxFractionDigits="2" />
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${not empty sessionScope.usuarioLogado}">
                                                    <c:forEach var="linea" items="${lineas}">
                                                        <c:if test="${linea.idProducto == item.producto.idProducto}">
                                                            <form action="${pageContext.request.contextPath}/Carrito"
                                                                method="post">
                                                                <input type="hidden" name="accion" value="eliminar">
                                                                <input type="hidden" name="idLinea"
                                                                    value="${linea.idLinea}">
                                                                <button type="submit"
                                                                    class="btn btn-danger btn-sm">Eliminar</button>
                                                            </form>
                                                        </c:if>
                                                    </c:forEach>
                                                </c:when>
                                                <c:otherwise>
                                                    <form action="${pageContext.request.contextPath}/Carrito"
                                                        method="post">
                                                        <input type="hidden" name="accion" value="eliminar">
                                                        <input type="hidden" name="idProducto"
                                                            value="${item.producto.idProducto}">
                                                        <button type="submit"
                                                            class="btn btn-danger btn-sm">Eliminar</button>
                                                    </form>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>

                        <div class="carrito-resumen">
                            <div class="resumen-row">
                                <span>Subtotal (sin IVA)</span>
                                <span>
                                    <fmt:formatNumber value="${total}" type="currency" currencySymbol="EUR"
                                        maxFractionDigits="2" />
                                </span>
                            </div>
                            <div class="resumen-row">
                                <span>IVA (21%)</span>
                                <span>
                                    <fmt:formatNumber value="${iva}" type="currency" currencySymbol="EUR"
                                        maxFractionDigits="2" />
                                </span>
                            </div>
                            <div class="resumen-row resumen-total">
                                <span>TOTAL</span>
                                <span>
                                    <fmt:formatNumber value="${totalConIva}" type="currency" currencySymbol="EUR"
                                        maxFractionDigits="2" />
                                </span>
                            </div>

                            <div class="d-flex gap-2 mt-2 justify-between flex-wrap">
                                <c:choose>
                                    <c:when test="${not empty sessionScope.usuarioLogado}">
                                        <form action="${pageContext.request.contextPath}/Carrito" method="post">
                                            <input type="hidden" name="accion" value="vaciar">
                                            <input type="hidden" name="idPedido" value="${idPedido}">
                                            <button type="submit" class="btn btn-secondary">Vaciar carrito</button>
                                        </form>
                                        <form action="${pageContext.request.contextPath}/Carrito" method="post">
                                            <input type="hidden" name="accion" value="finalizar">
                                            <input type="hidden" name="idPedido" value="${idPedido}">
                                            <button type="submit" class="btn btn-success">Finalizar pedido</button>
                                        </form>
                                    </c:when>
                                    <c:otherwise>
                                        <form action="${pageContext.request.contextPath}/Carrito" method="post">
                                            <input type="hidden" name="accion" value="vaciar">
                                            <button type="submit" class="btn btn-secondary">Vaciar</button>
                                        </form>
                                        <a href="${pageContext.request.contextPath}/Login" class="btn btn-primary">
                                            Inicia sesion para finalizar
                                        </a>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <jsp:include page="footer.jsp" />
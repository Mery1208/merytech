<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
            <jsp:include page="header.jsp" />

            <div class="main-content">
                <h2 class="page-title">Mis Pedidos</h2>

                <c:choose>
                    <c:when test="${empty pedidos}">
                        <div class="text-center" style="padding:4rem 0;">
                            <h3 style="margin-bottom:1rem;">Aun no tienes pedidos</h3>
                            <a href="${pageContext.request.contextPath}/Home" class="btn btn-primary">Ir a la tienda</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="pedido" items="${pedidos}">
                            <div style="background:var(--bg-card); border-radius:var(--radius); padding:1.5rem; box-shadow:var(--shadow); margin-bottom:1.5rem;"
                                class="fade-in">
                                <div class="d-flex justify-between align-center mb-2 flex-wrap gap-1">
                                    <div>
                                        <strong>Pedido #${pedido.idPedido}</strong>
                                        <span class="text-muted" style="margin-left:1rem;">
                                            <fmt:formatDate value="${pedido.fecha}" pattern="dd/MM/yyyy" />
                                        </span>
                                    </div>
                                    <div class="d-flex align-center gap-2">
                                        <span class="badge badge-success">Finalizado</span>
                                        <strong style="color:var(--primary);">
                                            Total:
                                            <fmt:formatNumber value="${pedido.importe + pedido.iva}" type="currency"
                                                currencySymbol="EUR" maxFractionDigits="2" />
                                        </strong>
                                    </div>
                                </div>

                                <table class="pedidos-table">
                                    <thead>
                                        <tr>
                                            <th>Producto</th>
                                            <th>Marca</th>
                                            <th>Precio unit.</th>
                                            <th>Cantidad</th>
                                            <th>Subtotal</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="linea" items="${pedido.lineas}">
                                            <tr>
                                                <td>${linea.producto.nombre}</td>
                                                <td>${linea.producto.marca}</td>
                                                <td>
                                                    <fmt:formatNumber value="${linea.producto.precio}" type="currency"
                                                        currencySymbol="EUR" maxFractionDigits="2" />
                                                </td>
                                                <td>${linea.cantidad}</td>
                                                <td style="font-weight:600;">
                                                    <fmt:formatNumber value="${linea.producto.precio * linea.cantidad}"
                                                        type="currency" currencySymbol="EUR" maxFractionDigits="2" />
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>

                                <div class="d-flex justify-between mt-2"
                                    style="font-size:0.9rem; color:var(--text-muted);">
                                    <span>Base imponible:
                                        <fmt:formatNumber value="${pedido.importe}" type="currency" currencySymbol="EUR"
                                            maxFractionDigits="2" />
                                    </span>
                                    <span>IVA (21%):
                                        <fmt:formatNumber value="${pedido.iva}" type="currency" currencySymbol="EUR"
                                            maxFractionDigits="2" />
                                    </span>
                                    <strong style="color:var(--text);">
                                        Total:
                                        <fmt:formatNumber value="${pedido.importe + pedido.iva}" type="currency"
                                            currencySymbol="EUR" maxFractionDigits="2" />
                                    </strong>
                                </div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>

            <jsp:include page="footer.jsp" />
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro - Tienda Online</title>
    <script>
        // Validación Cliente: Contraseñas iguales 
        function validarFormulario() {
            var p1 = document.getElementById("pass").value;
            var p2 = document.getElementById("repitePass").value;
            if (p1 != p2) {
                alert("Las contraseñas no coinciden");
                return false;
            }
            return true;
        }
    </script>
</head>
<body>
    <h1>Registro de Usuario</h1>
    
    <c:if test="${not empty error}">
        <p style="color:red; font-weight:bold;">Error: ${error}</p>
    </c:if>

    <form action="Registro" method="post" onsubmit="return validarFormulario()">
        <label>Email:</label><br>
        <input type="email" name="email" required><br>

        <label>Contraseña:</label><br>
        <input type="password" id="pass" name="password" required><br>

        <label>Repetir Contraseña:</label><br>
        <input type="password" id="repitePass" name="repitePassword" required><br>

        <label>Nombre:</label><br>
        <input type="text" name="nombre" required><br>

        <label>Apellidos:</label><br>
        <input type="text" name="apellidos" required><br>

        <label>NIF:</label><br>
        <input type="text" name="nif" required placeholder="12345678X"><br>

        <label>Teléfono:</label><br>
        <input type="text" name="telefono"><br>

        <label>Dirección:</label><br>
        <input type="text" name="direccion" required><br>

        <label>Código Postal:</label><br>
        <input type="text" name="codigoPostal" required maxlength="5"><br>

        <label>Localidad:</label><br>
        <input type="text" name="localidad" required><br>

        <label>Provincia:</label><br>
        <input type="text" name="provincia" required><br><br>

        <input type="submit" value="Registrarse">
        <a href="index.jsp">Volver</a>
    </form>
</body>
</html>
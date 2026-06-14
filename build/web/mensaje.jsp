<%-- 
    Document   : mensaje
    Created on : 11 jun 2026, 10:25:11 p. m.
    Author     : Usuario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado</title>
</head>
<body>

<%
    Boolean resultado = (Boolean) request.getAttribute("resultado");

    if (resultado != null && resultado) {
%>

<h2 style="color:blue;">✔ Producto registrado correctamente</h2>

<%
    } else {
%>

<h2 style="color:red;">❌ Error al registrar el producto</h2>

<%
    }
%>

<br>

<a href="productos.jsp">Registrar otro producto</a>
<br>
<a href="ListarProductosServlet">Ver productos</a>

</body>
</html>

<%-- 
    Document   : listarProductos
    Created on : 11 jun 2026, 8:44:53 p. m.
    Author     : Usuario
--%>

<%@page import="java.util.List"%>
<%@page import="Productos.com.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Productos</title>
</head>
<body>

<h2>Productos Registrados</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Stock</th>
    </tr>

<%
List<Producto> lista = (List<Producto>) request.getAttribute("productos");

if (lista != null) {
    for (Producto p : lista) {
%>

<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getNombre() %></td>
    <td><%= p.getPrecio() %></td>
    <td><%= p.getStock() %></td>
</tr>

<%
    }
}
%>

</table>

<br>

<a href="productos.jsp">Volver</a>

</body>
</html>

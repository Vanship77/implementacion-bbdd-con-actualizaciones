<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.ItemCarro" %>
<%@ page import="models.DetalleCarro" %>
<%
  DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
%>
<!DOCTYPE html>
<html>
<head>
  <title>Carro de Compras</title>
  <style>
    table {
      border-collapse: collapse;
      width: 100%;
      margin: 20px 0;
    }
    th, td {
      border: 1px solid #ddd;
      padding: 8px;
      text-align: left;
    }
    th {
      background-color: #f2f2f2;
    }
    .total-row {
      font-weight: bold;
      background-color: #e6f7ff;
    }
    .empty-cart {
      color: #666;
      font-style: italic;
      margin: 20px 0;
    }
    .actions {
      margin: 20px 0;
    }
    .actions a {
      display: inline-block;
      margin-right: 15px;
      padding: 8px 16px;
      background-color: #007bff;
      color: white;
      text-decoration: none;
      border-radius: 4px;
    }
    .actions a:hover {
      background-color: #0056b3;
    }
  </style>
</head>
<body>
<h1>Carro de Compras</h1>

<%
  if (detalleCarro == null || detalleCarro.getItems().isEmpty()) { // CORREGIDO: getItems()
%>
<p class="empty-cart">Lo sentimos, no hay productos en el carro de compras!</p>
<%
} else {
%>
<table>
  <thead>
  <tr>
    <th>ID Producto</th>
    <th>Nombre</th>
    <th>Precio</th>
    <th>Cantidad</th>
    <th>Subtotal</th>
  </tr>
  </thead>
  <tbody>
  <%
    for (ItemCarro item : detalleCarro.getItems()) { // CORREGIDO: getItems()
  %>
  <tr>
    <td><%= item.getProducto().getIdProducto() %></td>
    <td><%= item.getProducto().getNombre() %></td>
    <td>$<%= String.format("%.2f", item.getProducto().getPrecio()) %></td>
    <td><%= item.getCantidad() %></td>
    <td>$<%= String.format("%.2f", item.getSubtotal()) %></td>
  </tr>
  <%
    }
  %>
  <tr class="total-row">
    <td colspan="4" style="text-align: right">Total:</td>
    <td>$<%= String.format("%.2f", detalleCarro.getTotal()) %></td>
  </tr>
  </tbody>
</table>
<%
  }
%>

<div class="actions">
  <a href="productos">SEGUIR COMPRANDO</a> <!-- CORREGIDO: ruta relativa -->
  <a href="index.html">Volver al Inicio</a> <!-- CORREGIDO: ruta relativa -->

  <%
    if (detalleCarro != null && !detalleCarro.getItems().isEmpty()) { // CORREGIDO: getItems()
  %>
  <a href="vaciar-carrito"
     onclick="return confirm('¿Estás seguro de que quieres vaciar el carrito?')">
    Vaciar Carrito
  </a>
  <%
    }
  %>
</div>

</body>
</html>
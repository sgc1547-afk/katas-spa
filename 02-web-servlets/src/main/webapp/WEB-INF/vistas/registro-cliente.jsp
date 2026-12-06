<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Registro | Katas Spa</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/css/app.css">
</head>
<body>
<%@ include file="encabezado.jspf" %>
<main class="contenedor">
  <section class="tarjeta">
    <h1>Resultado del registro</h1>
    <% if (mensajeError != null) { %>
      <div class="alerta error"><%= Html.escapar(mensajeError) %></div>
      <a class="boton" href="<%= request.getContextPath() %>/index.html">Volver al formulario</a>
    <% } else if (mensajeOk != null) { %>
      <div class="alerta ok"><%= Html.escapar(mensajeOk) %></div>
      <a class="boton" href="<%= request.getContextPath() %>/citas?accion=nueva">Agendar una cita</a>
    <% } else { %>
      <p>Use el formulario de la pagina de inicio para registrar un cliente.</p>
      <a class="boton" href="<%= request.getContextPath() %>/index.html">Ir al formulario</a>
    <% } %>
  </section>
</main>
</body>
</html>

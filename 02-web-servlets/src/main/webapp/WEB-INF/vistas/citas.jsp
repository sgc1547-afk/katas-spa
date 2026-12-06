<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, co.katasspa.web.modelo.Cita" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Citas | Katas Spa</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/css/app.css">
</head>
<body>
<%@ include file="encabezado.jspf" %>
<main class="contenedor">
  <section class="tarjeta">
    <div class="encabezado-lista">
      <h1>Citas agendadas</h1>
      <a class="boton" href="<%= request.getContextPath() %>/citas?accion=nueva">Nueva cita</a>
    </div>

    <% if (mensajeOk != null) { %><div class="alerta ok"><%= Html.escapar(mensajeOk) %></div><% } %>
    <% if (mensajeError != null) { %><div class="alerta error"><%= Html.escapar(mensajeError) %></div><% } %>

    <%
        List<Cita> citas = (List<Cita>) request.getAttribute("citas");
        if (citas == null || citas.isEmpty()) {
    %>
      <p>No hay citas agendadas.</p>
    <% } else { %>
      <table>
        <thead>
          <tr>
            <th>#</th><th>Cliente</th><th>Servicio</th><th>Fecha</th><th>Hora</th><th>Estado</th><th>Acciones</th>
          </tr>
        </thead>
        <tbody>
        <% for (Cita cita : citas) { %>
          <tr>
            <td><%= cita.getIdCita() %></td>
            <td><%= Html.escapar(cita.getNombreCliente()) %></td>
            <td><%= Html.escapar(cita.getNombreServicio()) %></td>
            <td><%= cita.getFecha() %></td>
            <td><%= cita.getHora() %></td>
            <td><%= Html.escapar(cita.getEstado()) %></td>
            <td>
              <a class="boton" href="<%= request.getContextPath() %>/citas?accion=editar&id=<%= cita.getIdCita() %>">Editar</a>
              <form action="<%= request.getContextPath() %>/citas" method="post"
                    onsubmit="return confirm('¿Eliminar esta cita?');">
                <input type="hidden" name="accion" value="eliminar">
                <input type="hidden" name="id" value="<%= cita.getIdCita() %>">
                <button class="peligro" type="submit">Eliminar</button>
              </form>
            </td>
          </tr>
        <% } %>
        </tbody>
      </table>
      <p>Total de citas: <strong><%= citas.size() %></strong></p>
    <% } %>
  </section>
</main>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, co.katasspa.web.modelo.Cita, co.katasspa.web.modelo.Opcion" %>
<%
    Cita cita = (Cita) request.getAttribute("cita");
    List<Opcion> clientes = (List<Opcion>) request.getAttribute("clientes");
    List<Opcion> servicios = (List<Opcion>) request.getAttribute("servicios");
    boolean edicion = cita.getIdCita() > 0;
    String[] estados = {"PENDIENTE", "CONFIRMADA", "ATENDIDA", "CANCELADA"};
%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title><%= edicion ? "Editar cita" : "Agendar cita" %> | Katas Spa</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/css/app.css">
</head>
<body>
<%@ include file="encabezado.jspf" %>
<main class="contenedor">
  <section class="tarjeta">
    <h1><%= edicion ? "Editar cita #" + cita.getIdCita() : "Agendar cita" %></h1>

    <% if (mensajeError != null) { %><div class="alerta error"><%= Html.escapar(mensajeError) %></div><% } %>

    <form action="<%= request.getContextPath() %>/citas" method="post">
      <input type="hidden" name="accion" value="guardar">
      <input type="hidden" name="idCita" value="<%= cita.getIdCita() %>">

      <div class="fila">
        <label>Cliente
          <select name="idCliente" required>
            <option value="">Seleccione...</option>
            <% for (Opcion o : clientes) { %>
              <option value="<%= o.getId() %>" <%= o.getId() == cita.getIdCliente() ? "selected" : "" %>><%= Html.escapar(o.getTexto()) %></option>
            <% } %>
          </select>
        </label>
        <label>Servicio
          <select name="idServicio" required>
            <option value="">Seleccione...</option>
            <% for (Opcion o : servicios) { %>
              <option value="<%= o.getId() %>" <%= o.getId() == cita.getIdServicio() ? "selected" : "" %>><%= Html.escapar(o.getTexto()) %></option>
            <% } %>
          </select>
        </label>
      </div>

      <div class="fila">
        <label>Fecha
          <input type="date" name="fecha" required value="<%= cita.getFecha() == null ? "" : cita.getFecha() %>">
        </label>
        <label>Hora (8:00 a 19:00)
          <input type="time" name="hora" required min="08:00" max="18:59" value="<%= cita.getHora() == null ? "" : cita.getHora() %>">
        </label>
      </div>

      <% if (edicion) { %>
      <label>Estado
        <select name="estado">
          <% for (String e : estados) { %>
            <option <%= e.equals(cita.getEstado()) ? "selected" : "" %>><%= e %></option>
          <% } %>
        </select>
      </label>
      <% } %>

      <label>Observaciones
        <textarea name="observaciones" maxlength="300"><%= Html.escapar(cita.getObservaciones()) %></textarea>
      </label>

      <button type="submit"><%= edicion ? "Guardar cambios" : "Agendar" %></button>
      <a class="boton" href="<%= request.getContextPath() %>/citas">Cancelar</a>
    </form>
  </section>
</main>
</body>
</html>

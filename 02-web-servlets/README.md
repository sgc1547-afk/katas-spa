# Módulo web de citas (Servlets y JSP) – GA7-220501096-AA2-EV02

- `index.html`: formulario HTML de registro de clientes (método **POST**) y botón de consulta (método **GET**).
- `ClienteServlet` (`/clientes`): recibe el registro por POST, valida y guarda.
- `CitaServlet` (`/citas`): GET lista y muestra formularios; POST crea, actualiza y elimina citas.
- Vistas JSP en `WEB-INF/vistas` con directivas, scriptlets, expresiones e `include`.

## Ejecutar
1. Encender MySQL en XAMPP con la base `katas_spa`.
2. En esta carpeta: `mvn jetty:run` y abrir `http://localhost:8080`.
   (También se puede desplegar `target/katas-spa-web.war` en Tomcat 10).

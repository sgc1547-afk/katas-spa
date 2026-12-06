# Katas Spa – Sistema de agendamiento de citas

Proyecto formativo del programa **Análisis y Desarrollo de Software (SENA)**.

- **Aprendiz:** Juan Sebastián Garzón Martínez
- **Ficha:** 3186652
- **Instructor:** Andrés Mauricio Montoya Sánchez

Katas Spa es un spa en Bogotá. El sistema permite a los clientes consultar los servicios y agendar citas en línea, y al administrador gestionar las citas (confirmar, cancelar, eliminar).

## Estructura del repositorio

| Carpeta | Módulo | Tecnología | Evidencia |
|---|---|---|---|
| `00-sitio-web` | Sitio web inicial (prototipo) | HTML, CSS, JavaScript | – |
| `database` | Script de la base de datos | MySQL / MariaDB | Todas |
| `01-jdbc-crud` | Gestión de clientes por consola (CRUD) | Java 17 + JDBC | GA7-AA2-EV01 |
| `02-web-servlets` | Módulo web de citas | Servlets + JSP (Jakarta EE) | GA7-AA2-EV02 |
| `03-api-springboot` | API REST (login, servicios, clientes, citas) | Spring Boot 3 + JPA | GA7-AA3, AA5 |
| `04-frontend-react` | Interfaz web del cliente y del administrador | React 18 + Vite | GA7-AA4-EV03 |
| `05-android` | App móvil (Hola Mundo y Katas Spa) | Android (Java) | GA8-AA2 |

## Requisitos

- Java JDK 17 o superior
- XAMPP (MySQL/MariaDB) – usuario `root` sin contraseña
- IntelliJ IDEA Community (trae Maven incluido) o Maven 3.9
- Node.js 20 o superior
- Android Studio (solo para el módulo móvil)
- Postman (para probar la API)

## Puesta en marcha

1. Encender **MySQL** en el panel de XAMPP.
2. Crear la base de datos: abrir `http://localhost/phpmyadmin` → pestaña **Importar** → seleccionar `database/katas_spa.sql` → **Continuar**.
3. **API (Spring Boot):** abrir la carpeta `03-api-springboot` en IntelliJ y ejecutar `KatasSpaApiApplication`. Queda en `http://localhost:8081`. Al iniciar crea el usuario **admin / Admin123\***.
4. **Frontend (React):**
   ```bash
   cd 04-frontend-react
   npm install
   npm run dev
   ```
   Abrir `http://localhost:5173`.
5. **Módulo de consola (JDBC):** abrir `01-jdbc-crud` en IntelliJ y ejecutar `MenuClientes`.
6. **Módulo web (Servlets):** en `02-web-servlets` ejecutar `mvn jetty:run` y abrir `http://localhost:8080`.

## Endpoints principales de la API

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/auth/registro` | Registra un usuario |
| POST | `/api/auth/login` | Inicia sesión (200 satisfactoria / 401 error) |
| GET/POST | `/api/servicios` | Lista / crea servicios |
| GET/PUT/DELETE | `/api/servicios/{id}` | Consulta / actualiza / elimina un servicio |
| GET/POST | `/api/clientes` | Lista (filtro `?correo=`) / crea clientes |
| GET/PUT/DELETE | `/api/clientes/{id}` | Consulta / actualiza / elimina un cliente |
| GET/POST | `/api/citas` | Lista (filtros `?fecha=` `?idCliente=`) / agenda citas |
| GET/PUT/DELETE | `/api/citas/{id}` | Consulta / reprograma / elimina una cita |
| PATCH | `/api/citas/{id}/estado` | Cambia el estado de una cita |
| GET | `/api/personal` | Lista el personal activo |

La colección de Postman está en `03-api-springboot/postman/KatasSpa.postman_collection.json`.

## Integración continua

Cada `push` a GitHub ejecuta el flujo `.github/workflows/pruebas.yml`, que compila los módulos Java, corre las pruebas unitarias y compila el frontend. El resultado se ve en la pestaña **Actions** del repositorio.

## Reglas de negocio de las citas

- No se agendan citas en fechas pasadas.
- El spa no atiende los domingos.
- Horario de atención: 8:00 a.m. a 7:00 p.m.
- Un servicio no puede tener dos citas activas en la misma fecha y hora.

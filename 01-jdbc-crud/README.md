# Módulo de clientes (JDBC) – GA7-220501096-AA2-EV01

Aplicación de consola en Java que gestiona los clientes del spa con **inserción, consulta, actualización y eliminación** usando JDBC y `PreparedStatement`.

## Paquetes
- `co.katasspa.conexion` – `ConexionBD`: abre la conexión a MySQL.
- `co.katasspa.modelo` – `Cliente`: entidad con validaciones.
- `co.katasspa.dao` – `ClienteDAO`: operaciones CRUD.
- `co.katasspa.vista` – `MenuClientes`: menú de consola (clase principal).

## Ejecutar
1. Encender MySQL en XAMPP e importar `database/katas_spa.sql`.
2. Abrir esta carpeta en IntelliJ IDEA y ejecutar `MenuClientes`.
   (Con Maven: `mvn compile exec:java`).
3. Pruebas unitarias: `mvn test` (4 pruebas de validación).

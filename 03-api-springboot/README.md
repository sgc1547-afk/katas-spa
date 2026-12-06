# API REST de Katas Spa (Spring Boot) – GA7-220501096-AA3 y AA5

## Capas
- `modelo`: entidades JPA (`Usuario`, `Cliente`, `Servicio`, `Personal`, `Cita`).
- `repositorio`: interfaces Spring Data JPA.
- `dto`: objetos de entrada/salida con validaciones (`@NotBlank`, `@Email`, `@Pattern`).
- `servicio`: lógica de negocio (registro/login con BCrypt, reglas de agendamiento).
- `controlador`: endpoints REST.
- `excepcion`: manejo centralizado de errores en JSON (400, 401, 404, 409).
- `config`: BCrypt, CORS y creación del usuario administrador.

## Ejecutar
1. MySQL encendido con la base `katas_spa`.
2. Abrir en IntelliJ y ejecutar `KatasSpaApiApplication` (puerto 8081).
3. Pruebas unitarias: clic derecho en `src/test/java` → **Run 'All Tests'** (10 pruebas).
4. Postman: importar `postman/KatasSpa.postman_collection.json` y ejecutar las carpetas en orden.

Usuario administrador: `admin` / `Admin123*`.

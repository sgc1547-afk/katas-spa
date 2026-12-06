# Frontend de Katas Spa (React) – GA7-220501096-AA4-EV03

## Componentes
| Componente | Función |
|---|---|
| `BarraNavegacion` | Menú superior; cambia según la sesión |
| `Encabezado` | Encabezado con imagen y título |
| `PiePagina` | Pie de página |
| `Alerta` | Mensajes de éxito o error |
| `TarjetaServicio` | Tarjeta con nombre, descripción y precio de un servicio |
| `FormularioCita` | Formulario controlado con validaciones |
| `TablaCitas` | Tabla de citas del panel con cambio de estado |
| `RutaProtegida` | Restringe el panel al rol ADMIN |

Páginas: `Inicio`, `Servicios`, `Agendar`, `Ingresar`, `Registro`, `Panel`.
Estado global de la sesión con Context API (`SesionContexto`).

## Ejecutar
```bash
npm install
npm run dev
```
Abrir `http://localhost:5173` (la API debe estar encendida en el puerto 8081).

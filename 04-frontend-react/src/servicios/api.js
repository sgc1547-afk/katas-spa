/**
 * Modulo de comunicacion con la API REST de Katas Spa.
 * Todas las peticiones usan fetch y devuelven JSON.
 */
const URL_BASE = import.meta.env.VITE_API_URL || 'http://localhost:8081/api';

async function peticion(ruta, opciones = {}) {
  let respuesta;
  try {
    respuesta = await fetch(`${URL_BASE}${ruta}`, {
      headers: { 'Content-Type': 'application/json' },
      ...opciones
    });
  } catch {
    throw new Error('No hay conexion con la API. Verifique que el backend este encendido.');
  }
  if (respuesta.status === 204) {
    return null;
  }
  const datos = await respuesta.json().catch(() => ({}));
  if (!respuesta.ok) {
    const detalle = datos.errores ? Object.values(datos.errores).join('. ') : '';
    const error = new Error(detalle || datos.mensaje || 'Ocurrio un error inesperado');
    error.estado = respuesta.status;
    throw error;
  }
  return datos;
}

const enviar = (metodo, ruta, cuerpo) =>
  peticion(ruta, { method: metodo, body: JSON.stringify(cuerpo) });

export const api = {
  // Autenticacion
  registrar: (datos) => enviar('POST', '/auth/registro', datos),
  ingresar: (datos) => enviar('POST', '/auth/login', datos),

  // Servicios del spa
  listarServicios: () => peticion('/servicios'),

  // Clientes
  crearCliente: (datos) => enviar('POST', '/clientes', datos),
  buscarClientePorCorreo: (correo) => peticion(`/clientes?correo=${encodeURIComponent(correo)}`),

  // Personal
  listarPersonal: () => peticion('/personal'),

  // Citas
  listarCitas: () => peticion('/citas'),
  crearCita: (datos) => enviar('POST', '/citas', datos),
  cambiarEstadoCita: (id, estado) => enviar('PATCH', `/citas/${id}/estado`, { estado }),
  eliminarCita: (id) => peticion(`/citas/${id}`, { method: 'DELETE' })
};

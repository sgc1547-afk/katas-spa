const ESTADOS = ['PENDIENTE', 'CONFIRMADA', 'ATENDIDA', 'CANCELADA'];

/**
 * Tabla de citas del panel de administracion.
 * @param {{ citas: object[], onCambiarEstado: Function, onEliminar: Function }} props
 */
export default function TablaCitas({ citas, onCambiarEstado, onEliminar }) {
  if (citas.length === 0) {
    return <p className="empty-state">No hay citas agendadas.</p>;
  }
  return (
    <table>
      <thead>
        <tr>
          <th>Cliente</th>
          <th>Servicio</th>
          <th>Profesional</th>
          <th>Fecha</th>
          <th>Hora</th>
          <th>Estado</th>
          <th>Acciones</th>
        </tr>
      </thead>
      <tbody>
        {citas.map((cita) => (
          <tr key={cita.id}>
            <td>{cita.cliente}</td>
            <td>{cita.servicio}</td>
            <td>{cita.personal}</td>
            <td>{cita.fecha}</td>
            <td>{cita.hora}</td>
            <td>
              <select
                aria-label={`Estado de la cita ${cita.id}`}
                value={cita.estado}
                onChange={(e) => onCambiarEstado(cita.id, e.target.value)}
              >
                {ESTADOS.map((estado) => <option key={estado}>{estado}</option>)}
              </select>
            </td>
            <td>
              <button type="button" className="boton-peligro" onClick={() => onEliminar(cita.id)}>
                Eliminar
              </button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}

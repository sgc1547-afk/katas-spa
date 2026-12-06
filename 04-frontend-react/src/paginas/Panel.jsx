import { useCallback, useEffect, useState } from 'react';
import Encabezado from '../componentes/Encabezado.jsx';
import TablaCitas from '../componentes/TablaCitas.jsx';
import Alerta from '../componentes/Alerta.jsx';
import { api } from '../servicios/api.js';

/** Panel de administracion: gestion de citas (consultar, cambiar estado, eliminar). */
export default function Panel() {
  const [citas, setCitas] = useState([]);
  const [error, setError] = useState('');
  const [mensaje, setMensaje] = useState('');

  const cargar = useCallback(() => {
    api.listarCitas().then(setCitas).catch((e) => setError(e.message));
  }, []);

  useEffect(cargar, [cargar]);

  const cambiarEstado = async (id, estado) => {
    try {
      await api.cambiarEstadoCita(id, estado);
      setMensaje(`Cita #${id} actualizada a ${estado}`);
      cargar();
    } catch (e) {
      setError(e.message);
    }
  };

  const eliminar = async (id) => {
    if (!window.confirm('¿Eliminar esta cita?')) return;
    try {
      await api.eliminarCita(id);
      setMensaje(`Cita #${id} eliminada`);
      cargar();
    } catch (e) {
      setError(e.message);
    }
  };

  const hoy = new Date().toLocaleDateString('en-CA');
  const pendientes = citas.filter((c) => c.estado === 'PENDIENTE').length;
  const deHoy = citas.filter((c) => c.fecha === hoy).length;

  return (
    <>
      <Encabezado compacto />
      <main className="dashboard-page">
        <section className="dashboard container">
          <div className="dashboard-header">
            <div>
              <p className="dashboard-eyebrow">Administracion</p>
              <h1>Gestion de citas</h1>
            </div>
            <div className="dashboard-actions">
              <button className="dashboard-button" type="button" onClick={cargar}>Actualizar</button>
            </div>
          </div>

          <Alerta tipo="ok">{mensaje}</Alerta>
          <Alerta tipo="error">{error}</Alerta>

          <div className="dashboard-stats">
            <article><span>Citas registradas</span><strong>{citas.length}</strong></article>
            <article><span>Pendientes por confirmar</span><strong>{pendientes}</strong></article>
            <article><span>Citas de hoy</span><strong>{deHoy}</strong></article>
          </div>

          <div className="table-container">
            <TablaCitas citas={citas} onCambiarEstado={cambiarEstado} onEliminar={eliminar} />
          </div>
        </section>
      </main>
    </>
  );
}

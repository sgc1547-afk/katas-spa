import { useEffect, useState } from 'react';
import Encabezado from '../componentes/Encabezado.jsx';
import FormularioCita from '../componentes/FormularioCita.jsx';
import Alerta from '../componentes/Alerta.jsx';
import { api } from '../servicios/api.js';

/**
 * Agendamiento de citas. Registra al cliente (o lo reutiliza si el correo ya existe)
 * y luego crea la cita en la API.
 */
export default function Agendar() {
  const [servicios, setServicios] = useState([]);
  const [personal, setPersonal] = useState([]);
  const [mensaje, setMensaje] = useState('');
  const [error, setError] = useState('');
  const [enviando, setEnviando] = useState(false);

  useEffect(() => {
    Promise.all([api.listarServicios(), api.listarPersonal()])
      .then(([listaServicios, listaPersonal]) => {
        setServicios(listaServicios);
        setPersonal(listaPersonal);
      })
      .catch((e) => setError(e.message));
  }, []);

  const obtenerIdCliente = async (datos) => {
    const correo = datos.correo.trim().toLowerCase();
    const existentes = await api.buscarClientePorCorreo(correo);
    if (existentes.length > 0) return existentes[0].id;
    const nuevo = await api.crearCliente({
      nombre: datos.nombre.trim(),
      apellido: datos.apellido.trim(),
      correo,
      telefono: datos.telefono.trim()
    });
    return nuevo.id;
  };

  const agendar = async (datos) => {
    setMensaje('');
    setError('');
    setEnviando(true);
    try {
      const idCliente = await obtenerIdCliente(datos);
      const cita = await api.crearCita({
        idCliente,
        idServicio: Number(datos.idServicio),
        idPersonal: datos.idPersonal ? Number(datos.idPersonal) : null,
        fecha: datos.fecha,
        hora: datos.hora,
        observaciones: datos.observaciones
      });
      setMensaje(`Cita #${cita.id} agendada para el ${cita.fecha} a las ${cita.hora}. Te esperamos.`);
      return true;
    } catch (e) {
      setError(e.message);
      return false;
    } finally {
      setEnviando(false);
    }
  };

  return (
    <>
      <Encabezado compacto />
      <main className="contact-panel">
        <div className="contact-card">
          <h1>Agenda tu cita</h1>
          <p>Elige el servicio, la fecha y la hora. Atendemos de lunes a sabado de 8:00 a.m. a 7:00 p.m.</p>
          <Alerta tipo="ok">{mensaje}</Alerta>
          <Alerta tipo="error">{error}</Alerta>
          <FormularioCita servicios={servicios} personal={personal} onEnviar={agendar} enviando={enviando} />
        </div>
      </main>
    </>
  );
}

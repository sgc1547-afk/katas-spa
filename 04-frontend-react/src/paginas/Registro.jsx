import { useState } from 'react';
import { Link } from 'react-router-dom';
import Encabezado from '../componentes/Encabezado.jsx';
import Alerta from '../componentes/Alerta.jsx';
import { api } from '../servicios/api.js';

/** Registro de usuarios contra POST /api/auth/registro. */
export default function Registro() {
  const [datos, setDatos] = useState({ nombreUsuario: '', correo: '', contrasena: '', confirmacion: '' });
  const [mensaje, setMensaje] = useState('');
  const [error, setError] = useState('');

  const cambiar = (e) => setDatos({ ...datos, [e.target.name]: e.target.value });

  const enviar = async (e) => {
    e.preventDefault();
    setMensaje('');
    setError('');
    if (datos.contrasena !== datos.confirmacion) {
      setError('Las contrasenas no coinciden');
      return;
    }
    try {
      const { confirmacion, ...cuerpo } = datos;
      const respuesta = await api.registrar(cuerpo);
      setMensaje(`${respuesta.mensaje}. Ya puedes ingresar.`);
      setDatos({ nombreUsuario: '', correo: '', contrasena: '', confirmacion: '' });
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <>
      <Encabezado compacto />
      <main className="contact-panel">
        <div className="contact-card tarjeta-angosta">
          <h1>Crear cuenta</h1>
          <Alerta tipo="ok">{mensaje}</Alerta>
          <Alerta tipo="error">{error}</Alerta>
          <form onSubmit={enviar}>
            <label>Usuario<input name="nombreUsuario" value={datos.nombreUsuario} onChange={cambiar} minLength={4} required /></label>
            <label>Correo<input name="correo" type="email" value={datos.correo} onChange={cambiar} required /></label>
            <label>Contrasena (minimo 8 caracteres)<input name="contrasena" type="password" value={datos.contrasena} onChange={cambiar} minLength={8} required /></label>
            <label>Confirmar contrasena<input name="confirmacion" type="password" value={datos.confirmacion} onChange={cambiar} required /></label>
            <button type="submit">Registrarme</button>
          </form>
          <Link className="dashboard-link" to="/ingresar">Ya tengo cuenta</Link>
        </div>
      </main>
    </>
  );
}

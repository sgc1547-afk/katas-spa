import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import Encabezado from '../componentes/Encabezado.jsx';
import Alerta from '../componentes/Alerta.jsx';
import { api } from '../servicios/api.js';
import { useSesion } from '../contexto/SesionContexto.jsx';

/** Inicio de sesion contra POST /api/auth/login. */
export default function Ingresar() {
  const [datos, setDatos] = useState({ nombreUsuario: '', contrasena: '' });
  const [error, setError] = useState('');
  const { iniciarSesion } = useSesion();
  const navegar = useNavigate();

  const cambiar = (e) => setDatos({ ...datos, [e.target.name]: e.target.value });

  const enviar = async (e) => {
    e.preventDefault();
    setError('');
    if (!datos.nombreUsuario.trim() || !datos.contrasena) {
      setError('Ingrese usuario y contrasena');
      return;
    }
    try {
      const respuesta = await api.ingresar(datos);
      iniciarSesion(respuesta);
      navegar(respuesta.rol === 'ADMIN' ? '/panel' : '/agendar');
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <>
      <Encabezado compacto />
      <main className="contact-panel">
        <div className="contact-card tarjeta-angosta">
          <h1>Ingresar</h1>
          <Alerta tipo="error">{error}</Alerta>
          <form onSubmit={enviar}>
            <label>Usuario<input name="nombreUsuario" value={datos.nombreUsuario} onChange={cambiar} autoComplete="username" /></label>
            <label>Contrasena<input name="contrasena" type="password" value={datos.contrasena} onChange={cambiar} autoComplete="current-password" /></label>
            <button type="submit">Ingresar</button>
          </form>
          <Link className="dashboard-link" to="/registro">¿No tienes cuenta? Registrate</Link>
        </div>
      </main>
    </>
  );
}

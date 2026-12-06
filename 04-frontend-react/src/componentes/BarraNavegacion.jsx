import { NavLink, useNavigate } from 'react-router-dom';
import { useSesion } from '../contexto/SesionContexto.jsx';

/**
 * Barra de navegacion superior. Muestra enlaces distintos segun la sesion.
 */
export default function BarraNavegacion() {
  const { usuario, cerrarSesion } = useSesion();
  const navegar = useNavigate();

  const salir = () => {
    cerrarSesion();
    navegar('/');
  };

  const clase = ({ isActive }) => (isActive ? 'active' : undefined);

  return (
    <nav className="nav container" aria-label="Navegacion principal">
      <NavLink className="brand" to="/">KATAS SPA</NavLink>
      <div className="nav-links">
        <NavLink to="/" end className={clase}>Inicio</NavLink>
        <NavLink to="/servicios" className={clase}>Servicios</NavLink>
        <NavLink to="/agendar" className={clase}>Agendar</NavLink>
        {usuario?.rol === 'ADMIN' && <NavLink to="/panel" className={clase}>Panel</NavLink>}
        {usuario ? (
          <button type="button" className="nav-salir" onClick={salir}>
            Salir ({usuario.nombreUsuario})
          </button>
        ) : (
          <NavLink to="/ingresar" className={clase}>Ingresar</NavLink>
        )}
      </div>
    </nav>
  );
}

import { Navigate } from 'react-router-dom';
import { useSesion } from '../contexto/SesionContexto.jsx';

/**
 * Protege una ruta: si no hay sesion o el rol no coincide, envia a /ingresar.
 */
export default function RutaProtegida({ rol, children }) {
  const { usuario } = useSesion();
  if (!usuario || (rol && usuario.rol !== rol)) {
    return <Navigate to="/ingresar" replace />;
  }
  return children;
}

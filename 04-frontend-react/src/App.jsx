import { Navigate, Route, Routes } from 'react-router-dom';
import Inicio from './paginas/Inicio.jsx';
import Servicios from './paginas/Servicios.jsx';
import Agendar from './paginas/Agendar.jsx';
import Ingresar from './paginas/Ingresar.jsx';
import Registro from './paginas/Registro.jsx';
import Panel from './paginas/Panel.jsx';
import RutaProtegida from './componentes/RutaProtegida.jsx';

/**
 * Componente raiz: define las rutas (paginas) de la aplicacion.
 * El panel de administracion solo se muestra a usuarios con rol ADMIN.
 */
export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Inicio />} />
      <Route path="/servicios" element={<Servicios />} />
      <Route path="/agendar" element={<Agendar />} />
      <Route path="/ingresar" element={<Ingresar />} />
      <Route path="/registro" element={<Registro />} />
      <Route
        path="/panel"
        element={
          <RutaProtegida rol="ADMIN">
            <Panel />
          </RutaProtegida>
        }
      />
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}

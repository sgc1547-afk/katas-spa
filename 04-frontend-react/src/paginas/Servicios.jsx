import { useEffect, useState } from 'react';
import Encabezado from '../componentes/Encabezado.jsx';
import PiePagina from '../componentes/PiePagina.jsx';
import TarjetaServicio from '../componentes/TarjetaServicio.jsx';
import Alerta from '../componentes/Alerta.jsx';
import { api } from '../servicios/api.js';

const IMAGENES = [
  '/img/photo-1669093234697-b28cee17fbfb.avif',
  '/img/premium_photo-1683134297492-cce5fc6dae31.avif',
  '/img/premium_photo-1661255395799-a300794397fb.avif',
  '/img/photo-1722483173894-74b0de110e54.avif'
];

/** Catalogo de servicios cargado desde la API (GET /api/servicios). */
export default function Servicios() {
  const [servicios, setServicios] = useState([]);
  const [categoria, setCategoria] = useState('Todas');
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    api.listarServicios()
      .then(setServicios)
      .catch((e) => setError(e.message))
      .finally(() => setCargando(false));
  }, []);

  const categorias = ['Todas', ...new Set(servicios.map((s) => s.categoria))];
  const visibles = categoria === 'Todas' ? servicios : servicios.filter((s) => s.categoria === categoria);

  return (
    <>
      <Encabezado titulo="SERVICIOS" />
      <main className="details-page">
        <div className="container">
          <div className="filtros" role="group" aria-label="Filtrar por categoria">
            {categorias.map((c) => (
              <button key={c} type="button" className={c === categoria ? 'activo' : ''} onClick={() => setCategoria(c)}>
                {c}
              </button>
            ))}
          </div>
          <Alerta tipo="error">{error}</Alerta>
          {cargando && <p>Cargando servicios...</p>}
        </div>
        <div className="container service-details">
          {visibles.map((servicio, i) => (
            <TarjetaServicio key={servicio.id} servicio={servicio} imagen={IMAGENES[i % IMAGENES.length]} />
          ))}
        </div>
      </main>
      <PiePagina />
    </>
  );
}

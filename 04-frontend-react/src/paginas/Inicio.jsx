import { Link } from 'react-router-dom';
import Encabezado from '../componentes/Encabezado.jsx';
import PiePagina from '../componentes/PiePagina.jsx';

const DESTACADOS = [
  { imagen: '/img/photo-1669093234697-b28cee17fbfb.avif', titulo: 'Masajes Terapeuticos', texto: 'Relajantes' },
  { imagen: '/img/premium_photo-1683134297492-cce5fc6dae31.avif', titulo: 'Limpiezas Profundas', texto: 'Eliminacion de impurezas' },
  { imagen: '/img/premium_photo-1661255395799-a300794397fb.avif', titulo: 'Hidratacion y nutricion', texto: 'Mascarillas' },
  { imagen: '/img/photo-1722483173894-74b0de110e54.avif', titulo: 'Masajes', texto: 'Elementos especiales' }
];

/** Pagina de inicio: presentacion del spa y servicios destacados. */
export default function Inicio() {
  return (
    <>
      <Encabezado titulo="KATAS SPA" subtitulo="Tu cuidado, dejalo en nuestras manos" />
      <main>
        <section className="about container">
          <div className="about-mark" aria-hidden="true">✦</div>
          <div className="about-content">
            <h2>QUIENES SOMOS</h2>
            <p>
              Nuestro equipo esta dedicado a crear experiencias sensoriales unicas, combinando tecnicas
              ancestrales con un servicio calido y personalizado. Aqui, tu paz es nuestra prioridad absoluta.
            </p>
            <Link className="button-link" to="/agendar">Agenda tu cita</Link>
          </div>
        </section>

        <section className="services">
          <div className="container">
            <h2>Servicios</h2>
            <div className="service-grid">
              {DESTACADOS.map((item) => (
                <article key={item.titulo}>
                  <div className="service-image"><img src={item.imagen} alt={item.titulo} /></div>
                  <h3>{item.titulo}</h3>
                  <p>{item.texto}</p>
                </article>
              ))}
            </div>
          </div>
        </section>
      </main>
      <PiePagina />
    </>
  );
}

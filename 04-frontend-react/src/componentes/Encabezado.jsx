import BarraNavegacion from './BarraNavegacion.jsx';

/**
 * Encabezado con imagen de fondo. Recibe el titulo y el tipo de encabezado.
 * @param {{ titulo: string, subtitulo?: string, compacto?: boolean }} props
 */
export default function Encabezado({ titulo, subtitulo, compacto = false }) {
  const clases = ['hero'];
  if (titulo !== 'KATAS SPA') clases.push('page-hero');
  if (compacto) clases.push('compact-hero');

  return (
    <header className={clases.join(' ')}>
      <BarraNavegacion />
      {titulo && (
        <div className="hero-copy container">
          <h1>
            {titulo}
            {subtitulo && (<><br /><span>{subtitulo}</span></>)}
          </h1>
        </div>
      )}
    </header>
  );
}

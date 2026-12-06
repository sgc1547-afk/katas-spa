/** Formatea un numero como pesos colombianos. */
export const formatoPesos = (valor) =>
  new Intl.NumberFormat('es-CO', { style: 'currency', currency: 'COP', maximumFractionDigits: 0 }).format(valor);

/**
 * Tarjeta de un servicio del spa.
 * @param {{ servicio: object, imagen: string }} props
 */
export default function TarjetaServicio({ servicio, imagen }) {
  return (
    <article>
      <img src={imagen} alt={servicio.nombre} />
      <div>
        <h2>{servicio.nombre}</h2>
        <p>{servicio.descripcion}</p>
        <p className="detalle-servicio">
          <strong>{formatoPesos(servicio.precio)}</strong> &middot; {servicio.duracionMin} minutos &middot; {servicio.categoria}
        </p>
      </div>
    </article>
  );
}

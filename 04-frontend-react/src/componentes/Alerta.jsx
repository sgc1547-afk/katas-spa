/**
 * Mensaje de exito o error.
 * @param {{ tipo: 'ok' | 'error', children: React.ReactNode }} props
 */
export default function Alerta({ tipo = 'ok', children }) {
  if (!children) return null;
  return (
    <div className={`alerta alerta-${tipo}`} role={tipo === 'error' ? 'alert' : 'status'}>
      {children}
    </div>
  );
}

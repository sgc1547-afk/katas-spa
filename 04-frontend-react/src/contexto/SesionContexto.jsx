import { createContext, useContext, useState } from 'react';

/**
 * Contexto global con el usuario que inicio sesion.
 * Se guarda en sessionStorage para no perderlo al recargar la pagina.
 */
const SesionContexto = createContext(null);
const CLAVE = 'katasUsuario';

function leerUsuarioGuardado() {
  try {
    return JSON.parse(sessionStorage.getItem(CLAVE));
  } catch {
    return null;
  }
}

export function SesionProvider({ children }) {
  const [usuario, setUsuario] = useState(leerUsuarioGuardado);

  const iniciarSesion = (datos) => {
    const sesion = { id: datos.idUsuario, nombreUsuario: datos.nombreUsuario, rol: datos.rol };
    sessionStorage.setItem(CLAVE, JSON.stringify(sesion));
    setUsuario(sesion);
  };

  const cerrarSesion = () => {
    sessionStorage.removeItem(CLAVE);
    setUsuario(null);
  };

  return (
    <SesionContexto.Provider value={{ usuario, iniciarSesion, cerrarSesion }}>
      {children}
    </SesionContexto.Provider>
  );
}

export const useSesion = () => useContext(SesionContexto);

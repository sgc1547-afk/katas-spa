import { useState } from 'react';

const VACIO = {
  nombre: '', apellido: '', correo: '', telefono: '',
  idServicio: '', idPersonal: '', fecha: '', hora: '', observaciones: ''
};

/** Fecha de hoy en formato yyyy-MM-dd (para el atributo min del calendario). */
const hoy = () => new Date().toLocaleDateString('en-CA');

/**
 * Valida en el navegador antes de enviar (la API vuelve a validar).
 * @returns {object} errores por campo
 */
export function validarCita(datos, fechaHoy = hoy()) {
  const errores = {};
  if (!/^[\p{L} ]{2,80}$/u.test(datos.nombre.trim())) errores.nombre = 'Ingrese un nombre valido (solo letras)';
  if (!/^[\p{L} ]{2,80}$/u.test(datos.apellido.trim())) errores.apellido = 'Ingrese un apellido valido (solo letras)';
  if (!/^[\w.+-]+@[\w-]+(\.[\w-]+)+$/.test(datos.correo.trim())) errores.correo = 'Ingrese un correo valido';
  if (!/^\d{7,10}$/.test(datos.telefono.trim())) errores.telefono = 'El telefono debe tener entre 7 y 10 digitos';
  if (!datos.idServicio) errores.idServicio = 'Seleccione un servicio';
  if (!datos.fecha) {
    errores.fecha = 'Seleccione una fecha';
  } else if (datos.fecha < fechaHoy) {
    errores.fecha = 'La fecha no puede ser anterior a hoy';
  } else if (new Date(`${datos.fecha}T12:00:00`).getDay() === 0) {
    errores.fecha = 'El spa no atiende los domingos';
  }
  if (!datos.hora) {
    errores.hora = 'Seleccione una hora';
  } else if (datos.hora < '08:00' || datos.hora >= '19:00') {
    errores.hora = 'El horario es de 8:00 a.m. a 7:00 p.m.';
  }
  return errores;
}

/**
 * Formulario controlado para agendar una cita.
 * @param {{ servicios: object[], personal: object[], onEnviar: Function, enviando: boolean }} props
 */
export default function FormularioCita({ servicios, personal, onEnviar, enviando }) {
  const [datos, setDatos] = useState(VACIO);
  const [errores, setErrores] = useState({});

  const cambiar = (evento) => {
    const { name, value } = evento.target;
    setDatos((anterior) => ({ ...anterior, [name]: value }));
    setErrores((anterior) => ({ ...anterior, [name]: undefined }));
  };

  const enviar = async (evento) => {
    evento.preventDefault();
    const encontrados = validarCita(datos);
    setErrores(encontrados);
    if (Object.keys(encontrados).length > 0) return;
    const exito = await onEnviar(datos);
    if (exito) setDatos(VACIO);
  };

  const campo = (nombre, etiqueta, props = {}) => (
    <label>
      {etiqueta}
      <input name={nombre} value={datos[nombre]} onChange={cambiar} {...props} />
      {errores[nombre] && <small className="error-campo">{errores[nombre]}</small>}
    </label>
  );

  return (
    <form onSubmit={enviar} noValidate>
      <div className="form-row">
        {campo('nombre', 'Nombre', { maxLength: 80 })}
        {campo('apellido', 'Apellido', { maxLength: 80 })}
      </div>
      <div className="form-row">
        {campo('correo', 'Correo', { type: 'email', maxLength: 100 })}
        {campo('telefono', 'Telefono', { type: 'tel', maxLength: 10 })}
      </div>
      <div className="form-row">
        <label>
          Servicio
          <select name="idServicio" value={datos.idServicio} onChange={cambiar}>
            <option value="">Seleccione...</option>
            {servicios.map((s) => (
              <option key={s.id} value={s.id}>{s.nombre}</option>
            ))}
          </select>
          {errores.idServicio && <small className="error-campo">{errores.idServicio}</small>}
        </label>
        <label>
          Profesional (opcional)
          <select name="idPersonal" value={datos.idPersonal} onChange={cambiar}>
            <option value="">Sin preferencia</option>
            {personal.map((p) => (
              <option key={p.id} value={p.id}>{p.nombre} - {p.especialidad}</option>
            ))}
          </select>
        </label>
      </div>
      <div className="form-row">
        {campo('fecha', 'Fecha', { type: 'date', min: hoy() })}
        {campo('hora', 'Hora', { type: 'time', min: '08:00', max: '18:59' })}
      </div>
      <label>
        Observaciones
        <textarea name="observaciones" value={datos.observaciones} onChange={cambiar} maxLength={300} />
      </label>
      <button type="submit" disabled={enviando}>{enviando ? 'Enviando...' : 'Agendar'}</button>
    </form>
  );
}

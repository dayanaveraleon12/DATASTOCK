/**
 * Botones de "Accesos de prueba" de la pantalla de login.
 * Solo rellenan el usuario: la contraseña la escribe la persona.
 * Cambia o borra estos correos según los usuarios que existan en tu base de datos.
 * Si la lista queda vacía, el bloque de accesos de prueba no se muestra.
 */
export const DEMO_ACCESSES: { label: string; username: string }[] = [
  { label: 'Empresario', username: 'empresario@datastock.com' },
  { label: 'Admin', username: 'admin@datastock.com' },
  { label: 'Empleado 1', username: 'empleado1@datastock.com' },
  { label: 'Empleado 2', username: 'empleado2@datastock.com' },
  { label: 'Empleado 3', username: 'empleado3@datastock.com' },
  { label: 'Empleado 4', username: 'empleado4@datastock.com' },
];

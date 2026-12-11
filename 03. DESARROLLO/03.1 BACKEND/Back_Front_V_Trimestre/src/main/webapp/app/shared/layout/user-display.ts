/** Nombre para mostrar: "Nombre Apellido" o, si no hay, el login. */
export const displayName = (account: { firstName?: string; lastName?: string; login?: string } = {}): string => {
  const full = [account.firstName, account.lastName].filter(Boolean).join(' ').trim();
  if (full) return full;
  const login = account.login ?? '';
  return login ? login.charAt(0).toUpperCase() + login.slice(1) : 'Usuario';
};

/** Iniciales para el avatar: "Carlos Rodríguez" -> "CR". */
export const initials = (name: string): string => {
  const parts = name.trim().split(/\s+/).filter(Boolean);
  if (parts.length === 0) return '?';
  const letters = parts.length === 1 ? parts[0].slice(0, 2) : parts[0][0] + parts[parts.length - 1][0];
  return letters.toUpperCase();
};

import { useCallback, useEffect, useState } from 'react';

export type ThemeName = 'dark' | 'light';

const STORAGE_KEY = 'datastock-theme';

const readStoredTheme = (): ThemeName => {
  try {
    return localStorage.getItem(STORAGE_KEY) === 'light' ? 'light' : 'dark';
  } catch {
    return 'dark';
  }
};

/** Pone el tema en <html>: nuestro CSS usa data-theme y Bootstrap usa data-bs-theme. */
export const applyTheme = (theme: ThemeName) => {
  document.documentElement.dataset.theme = theme;
  document.documentElement.dataset.bsTheme = theme;
};

/** Cambia entre tema oscuro y claro y recuerda la elección en el navegador. */
export const useTheme = () => {
  const [theme, setTheme] = useState<ThemeName>(readStoredTheme);

  useEffect(() => {
    applyTheme(theme);
    try {
      localStorage.setItem(STORAGE_KEY, theme);
    } catch {
      // si el navegador no deja guardar, el tema solo dura esta sesión
    }
  }, [theme]);

  const toggleTheme = useCallback(() => setTheme(current => (current === 'dark' ? 'light' : 'dark')), []);

  return { theme, toggleTheme };
};

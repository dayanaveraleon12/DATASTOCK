import React, { useLayoutEffect } from 'react';

import { useAppDispatch } from 'app/config/store';
import { logout } from 'app/shared/reducers/authentication';

export const Logout = () => {
  const dispatch = useAppDispatch();

  useLayoutEffect(() => {
    dispatch(logout());
    // Recarga en la raíz: allí la app te lleva al login con la sesión ya limpia
    globalThis.location.assign('/');
  }, [dispatch]);

  return <div className="p-5 text-center text-muted">Cerrando sesión...</div>;
};

export default Logout;

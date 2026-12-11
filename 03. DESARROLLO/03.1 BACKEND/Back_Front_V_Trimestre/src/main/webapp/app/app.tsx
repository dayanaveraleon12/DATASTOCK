import 'react-toastify/dist/ReactToastify.css';
import './app.scss';
import 'app/config/dayjs';

import React, { useEffect, useState } from 'react';
import { BrowserRouter } from 'react-router';

import { ToastContainer } from 'react-toastify';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import AppRoutes from 'app/routes';
import ErrorBoundary from 'app/shared/error/error-boundary';
import Header from 'app/shared/layout/header/header';
import Sidebar from 'app/shared/layout/sidebar/sidebar';
import { useTheme } from 'app/shared/layout/theme/use-theme';
import { getProfile } from 'app/shared/reducers/application-profile';
import { getSession } from 'app/shared/reducers/authentication';

const baseHref = document.querySelector('base')!.getAttribute('href')!.replace(/\/$/, '');

export const App = () => {
  const dispatch = useAppDispatch();
  const [menuOpen, setMenuOpen] = useState(false);

  // Aplica el tema guardado (oscuro/claro) desde que carga la app
  useTheme();

  useEffect(() => {
    dispatch(getSession());
    dispatch(getProfile());
  }, []);

  const isAuthenticated = useAppSelector(state => state.authentication.isAuthenticated);
  const sessionHasBeenFetched = useAppSelector(state => state.authentication.sessionHasBeenFetched);
  const isOpenAPIEnabled = useAppSelector(state => state.applicationProfile.isOpenAPIEnabled);

  const closeMenu = () => setMenuOpen(false);

  return (
    <BrowserRouter basename={baseHref}>
      <div className="app-container">
        <ToastContainer position="top-right" className="toastify-container" toastClassName="toastify-toast" />

        {!sessionHasBeenFetched && <div className="ds-public" aria-busy="true" />}

        {sessionHasBeenFetched && isAuthenticated && (
          <>
            <Sidebar isOpenAPIEnabled={isOpenAPIEnabled} open={menuOpen} onNavigate={closeMenu} />
            <div className={`ds-backdrop${menuOpen ? ' is-open' : ''}`} onClick={closeMenu} aria-hidden="true" />
            <div className="ds-main">
              <ErrorBoundary>
                <Header onMenuClick={() => setMenuOpen(open => !open)} />
              </ErrorBoundary>
              <main className="ds-content" id="app-view-container">
                <ErrorBoundary>
                  <AppRoutes />
                </ErrorBoundary>
              </main>
            </div>
          </>
        )}

        {sessionHasBeenFetched && !isAuthenticated && (
          <div className="ds-public">
            <ErrorBoundary>
              <AppRoutes />
            </ErrorBoundary>
          </div>
        )}
      </div>
    </BrowserRouter>
  );
};

export default App;

import React, { Suspense } from 'react';
import { Navigate, Route } from 'react-router';

import EntitiesRoutes from 'app/entities/routes';
import Activate from 'app/modules/account/activate/activate';
import PasswordResetFinish from 'app/modules/account/password-reset/finish/password-reset-finish';
import PasswordResetInit from 'app/modules/account/password-reset/init/password-reset-init';
import Register from 'app/modules/account/register/register';
import Dashboard from 'app/modules/dashboard/dashboard';
import Inventario from 'app/modules/inventario/inventario';
import Login from 'app/modules/login/login';
import Logout from 'app/modules/login/logout';
import PrivateRoute from 'app/shared/auth/private-route';
import { useAppSelector } from 'app/config/store';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import { Authority } from 'app/shared/jhipster/constants';

const loading = <div className="text-center text-muted py-5">Cargando...</div>;

/** La raíz "/" no tiene página propia: lleva al dashboard (con sesión) o al login. */
const HomeRedirect = () => {
  const isAuthenticated = useAppSelector(state => state.authentication.isAuthenticated);
  return <Navigate to={isAuthenticated ? '/dashboard' : '/login'} replace />;
};

/** Páginas públicas pequeñas (registro, recuperar contraseña) dentro de una tarjeta centrada. */
const PublicCard = ({ children }: { children: React.ReactNode }) => <div className="ds-public-card">{children}</div>;

const Account = React.lazy(() => import('app/modules/account'));

const Admin = React.lazy(() => import('app/modules/administration'));
const AppRoutes = () => {
  return (
    <div className="view-routes">
      <Suspense fallback={loading}>
        <ErrorBoundaryRoutes>
          <Route index element={<HomeRedirect />} />
          <Route
            path="dashboard"
            element={
              <PrivateRoute>
                <Dashboard />
              </PrivateRoute>
            }
          />
          <Route
            path="inventario"
            element={
              <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
                <Inventario />
              </PrivateRoute>
            }
          />
          <Route path="login" element={<Login />} />
          <Route path="logout" element={<Logout />} />
          <Route path="account">
            <Route
              path="*"
              element={
                <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.USER]}>
                  <Account />
                </PrivateRoute>
              }
            />
            <Route
              path="register"
              element={
                <PublicCard>
                  <Register />
                </PublicCard>
              }
            />
            <Route
              path="activate"
              element={
                <PublicCard>
                  <Activate />
                </PublicCard>
              }
            />
            <Route path="reset">
              <Route
                path="request"
                element={
                  <PublicCard>
                    <PasswordResetInit />
                  </PublicCard>
                }
              />
              <Route
                path="finish"
                element={
                  <PublicCard>
                    <PasswordResetFinish />
                  </PublicCard>
                }
              />
            </Route>
          </Route>
          <Route
            path="admin/*"
            element={
              <PrivateRoute hasAnyAuthorities={[Authority.ADMIN]}>
                <Admin />
              </PrivateRoute>
            }
          />
          <Route
            path="*"
            element={
              <PrivateRoute hasAnyAuthorities={[Authority.USER]}>
                <EntitiesRoutes />
              </PrivateRoute>
            }
          />
        </ErrorBoundaryRoutes>
      </Suspense>
    </div>
  );
};

export default AppRoutes;

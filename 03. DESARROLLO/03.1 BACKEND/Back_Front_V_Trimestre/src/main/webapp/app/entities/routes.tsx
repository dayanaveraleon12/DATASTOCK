import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';

import Categoria from './categoria';
import Codigo from './codigo';
import Cuenta from './cuenta';
import CuentaSitio from './cuenta-sitio';
import EstadoProducto from './estado-producto';
import Lote from './lote';
import Marca from './marca';
import MotivoSalida from './motivo-salida';
import Presentacion from './presentacion';
import Producto from './producto';
import ProductoSitio from './producto-sitio';
import ProductoSitioSalida from './producto-sitio-salida';
import Remision from './remision';
import Salida from './salida';
import Sitio from './sitio';
import TipoDocumento from './tipo-documento';
import Traslado from './traslado';
import TrasladoProductoSitio from './traslado-producto-sitio';
import PrivateRoute from 'app/shared/auth/private-route';
import { Authority } from 'app/shared/jhipster/constants';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/tipo-documento/*" element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO]}>
              <TipoDocumento />
            </PrivateRoute>
          }
        />
        <Route
          path="/cuenta/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO]}>
              <Cuenta />
            </PrivateRoute>
          }
        />
        <Route
          path="/categoria/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Categoria />
            </PrivateRoute>
          }
        />
        <Route
          path="/marca/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Marca />
            </PrivateRoute>
          }
        />
        <Route
          path="/presentacion/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Presentacion />
            </PrivateRoute>
          }
        />
        <Route
          path="/estado-producto/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <EstadoProducto />
            </PrivateRoute>
          }
        />
        <Route
          path="/producto/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Producto />
            </PrivateRoute>
          }
        />
        <Route
          path="/lote/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Lote />
            </PrivateRoute>
          }
        />
        <Route
          path="/producto-sitio/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <ProductoSitio />
            </PrivateRoute>
          }
        />
        <Route
          path="/producto-sitio-salida/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <ProductoSitioSalida />
            </PrivateRoute>
          }
        />
        <Route
          path="/sitio/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <Sitio />
            </PrivateRoute>
          }
        />
        <Route
          path="/cuenta-sitio/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <CuentaSitio />
            </PrivateRoute>
          }
        />
        <Route
          path="/codigo/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <Codigo />
            </PrivateRoute>
          }
        />
        <Route
          path="/remision/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Remision />
            </PrivateRoute>
          }
        />
        <Route
          path="/traslado/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA, Authority.EMPLEADO]}>
              <Traslado />
            </PrivateRoute>
          }
        />
        <Route
          path="/traslado-producto-sitio/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <TrasladoProductoSitio />
            </PrivateRoute>
          }
        />
        <Route
          path="/motivo-salida/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <MotivoSalida />
            </PrivateRoute>
          }
        />
        <Route
          path="/salida/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPRESARIO, Authority.BODEGA]}>
              <Salida />
            </PrivateRoute>
          }
        />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};

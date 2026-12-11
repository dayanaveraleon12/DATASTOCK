import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import ProductoSitioSalida from './producto-sitio-salida';
import ProductoSitioSalidaDeleteDialog from './producto-sitio-salida-delete-dialog';
import ProductoSitioSalidaDetail from './producto-sitio-salida-detail';
import ProductoSitioSalidaUpdate from './producto-sitio-salida-update';

const ProductoSitioSalidaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<ProductoSitioSalida />} />
    <Route path="new" element={<ProductoSitioSalidaUpdate />} />
    <Route path=":id">
      <Route index element={<ProductoSitioSalidaDetail />} />
      <Route path="edit" element={<ProductoSitioSalidaUpdate />} />
      <Route path="delete" element={<ProductoSitioSalidaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ProductoSitioSalidaRoutes;

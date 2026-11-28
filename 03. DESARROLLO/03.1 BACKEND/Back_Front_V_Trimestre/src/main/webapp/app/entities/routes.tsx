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
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/tipo-documento/*" element={<TipoDocumento />} />
        <Route path="/cuenta/*" element={<Cuenta />} />
        <Route path="/categoria/*" element={<Categoria />} />
        <Route path="/marca/*" element={<Marca />} />
        <Route path="/presentacion/*" element={<Presentacion />} />
        <Route path="/estado-producto/*" element={<EstadoProducto />} />
        <Route path="/producto/*" element={<Producto />} />
        <Route path="/lote/*" element={<Lote />} />
        <Route path="/producto-sitio/*" element={<ProductoSitio />} />
        <Route path="/producto-sitio-salida/*" element={<ProductoSitioSalida />} />
        <Route path="/sitio/*" element={<Sitio />} />
        <Route path="/cuenta-sitio/*" element={<CuentaSitio />} />
        <Route path="/codigo/*" element={<Codigo />} />
        <Route path="/remision/*" element={<Remision />} />
        <Route path="/traslado/*" element={<Traslado />} />
        <Route path="/traslado-producto-sitio/*" element={<TrasladoProductoSitio />} />
        <Route path="/motivo-salida/*" element={<MotivoSalida />} />
        <Route path="/salida/*" element={<Salida />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};

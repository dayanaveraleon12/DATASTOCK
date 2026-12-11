import { useEffect, useState } from 'react';

import axios from 'axios';

import { IProductoSitio } from 'app/shared/model/producto-sitio.model';
import { IRemision } from 'app/shared/model/remision.model';

/** Un producto con menos unidades que esto en un sitio se considera "stock bajo". */
export const LOW_STOCK_LIMIT = 30;

export interface ITopProduct {
  name: string;
  units: number;
}

export interface ILowStockItem {
  id: number;
  product: string;
  site: string;
  units: number;
}

export interface IDashboardData {
  loading: boolean;
  totalStock: number;
  productsCount: number;
  sitesCount: number;
  /** null cuando el usuario no tiene permiso para ver usuarios (solo ADMIN). */
  usersCount: number | null;
  lowStock: ILowStockItem[];
  topProducts: ITopProduct[];
}

const countFrom = (response: { headers: Record<string, string>; data: unknown[] }) => {
  const header = Number(response.headers['x-total-count']);
  return Number.isFinite(header) && header > 0 ? header : response.data.length;
};

/**
 * Pide a la API los datos del dashboard. Cada consulta es independiente:
 * si una falla (por ejemplo por permisos), el resto del dashboard sigue funcionando.
 */
export const useDashboardData = (canSeeUsers: boolean): IDashboardData => {
  const [data, setData] = useState<IDashboardData>({
    loading: true,
    totalStock: 0,
    productsCount: 0,
    sitesCount: 0,
    usersCount: null,
    lowStock: [],
    topProducts: [],
  });

  useEffect(() => {
    let cancelled = false;

    const load = async () => {
      const [stockResult, productsResult, sitesResult, usersResult, remisionesResult] = await Promise.allSettled([
        axios.get<IProductoSitio[]>('api/producto-sitios?size=1000'),
        axios.get<unknown[]>('api/productos?size=1'),
        axios.get<unknown[]>('api/sitios?size=1'),
        canSeeUsers ? axios.get<unknown[]>('api/admin/users?size=1') : Promise.reject(new Error('sin permiso')),
        axios.get<IRemision[]>('api/remisions?size=1000'),
      ]);

      const stock = stockResult.status === 'fulfilled' ? stockResult.value.data : [];
      const remisiones = remisionesResult.status === 'fulfilled' ? remisionesResult.value.data : [];

      // La remisión solo trae el id del producto-sitio; el nombre del producto se busca en el stock
      const productNameByStockId = new Map<number, string>();
      stock.forEach(row => {
        if (row.id !== undefined && row.producto?.nombreEspecificacion) {
          productNameByStockId.set(row.id, row.producto.nombreEspecificacion);
        }
      });

      const unitsByProduct = new Map<string, number>();
      remisiones.forEach(remision => {
        const name = remision.productoSitio?.id === undefined ? undefined : productNameByStockId.get(remision.productoSitio.id);
        if (name) {
          unitsByProduct.set(name, (unitsByProduct.get(name) ?? 0) + (remision.cantidadRemitida ?? 0));
        }
      });

      if (cancelled) return;
      setData({
        loading: false,
        totalStock: stock.reduce((sum, row) => sum + (row.cantidadSitio ?? 0), 0),
        productsCount: productsResult.status === 'fulfilled' ? countFrom(productsResult.value as any) : 0,
        sitesCount: sitesResult.status === 'fulfilled' ? countFrom(sitesResult.value as any) : 0,
        usersCount: usersResult.status === 'fulfilled' ? countFrom(usersResult.value as any) : null,
        lowStock: stock
          .filter(row => (row.cantidadSitio ?? 0) < LOW_STOCK_LIMIT)
          .map(row => ({
            id: row.id!,
            product: row.producto?.nombreEspecificacion ?? 'Producto sin nombre',
            site: row.sitio?.nombre ?? 'Sin sitio',
            units: row.cantidadSitio ?? 0,
          }))
          .sort((a, b) => a.units - b.units),
        topProducts: [...unitsByProduct.entries()]
          .map(([name, units]) => ({ name, units }))
          .sort((a, b) => b.units - a.units)
          .slice(0, 10),
      });
    };

    load();
    return () => {
      cancelled = true;
    };
  }, [canSeeUsers]);

  return data;
};

import { useEffect, useState } from 'react';

import axios from 'axios';
import dayjs, { Dayjs } from 'dayjs';

import { ILote } from 'app/shared/model/lote.model';
import { IProducto } from 'app/shared/model/producto.model';
import { IProductoSitio } from 'app/shared/model/producto-sitio.model';
import { ISitio } from 'app/shared/model/sitio.model';

export interface IInventoryRow {
  key: string;
  productId?: number;
  name: string;
  brand: string;
  category: string;
  presentation: string;
  stock: number;
  lot: string;
  expiry: Dayjs | null;
  siteId?: number;
}

export interface IInventoryData {
  loading: boolean;
  failed: boolean;
  sites: ISitio[];
  rows: IInventoryRow[];
}

/**
 * La API de producto-sitio solo trae el id y el nombre del producto y el código del lote.
 * Por eso se piden también los productos y los lotes completos y se unen por id.
 */
export const useInventoryData = (): IInventoryData => {
  const [data, setData] = useState<IInventoryData>({ loading: true, failed: false, sites: [], rows: [] });

  useEffect(() => {
    let cancelled = false;

    Promise.all([
      axios.get<ISitio[]>('api/sitios?size=200&sort=id,asc'),
      axios.get<IProductoSitio[]>('api/producto-sitios?size=1000'),
      axios.get<IProducto[]>('api/productos?size=1000'),
      axios.get<ILote[]>('api/lotes?size=1000'),
    ])
      .then(([sitesResponse, stockResponse, productsResponse, lotsResponse]) => {
        if (cancelled) return;

        const productById = new Map(productsResponse.data.map(product => [product.id, product]));
        const lotById = new Map(lotsResponse.data.map(lot => [lot.id, lot]));

        const rows: IInventoryRow[] = stockResponse.data.map(item => {
          const product = productById.get(item.producto?.id);
          const lot = lotById.get(item.lote?.id);
          return {
            key: `stock-${item.id}`,
            productId: item.producto?.id,
            name: item.producto?.nombreEspecificacion ?? product?.nombreEspecificacion ?? 'Producto sin nombre',
            brand: product?.marca?.marca ?? '—',
            category: product?.categoria?.nombre ?? '—',
            presentation: product?.presentacion?.tipoPresentacion ?? '—',
            stock: item.cantidadSitio ?? 0,
            lot: item.lote?.codigoLote ?? lot?.codigoLote ?? '—',
            expiry: lot?.fechaVencimiento ? dayjs(lot.fechaVencimiento) : null,
            siteId: item.sitio?.id,
          };
        });

        setData({ loading: false, failed: false, sites: sitesResponse.data, rows });
      })
      .catch(() => {
        if (!cancelled) setData({ loading: false, failed: true, sites: [], rows: [] });
      });

    return () => {
      cancelled = true;
    };
  }, []);

  return data;
};

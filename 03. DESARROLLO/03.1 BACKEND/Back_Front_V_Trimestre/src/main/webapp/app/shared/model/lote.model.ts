import dayjs from 'dayjs';

import { IProducto } from 'app/shared/model/producto.model';

export interface ILote {
  id?: number;
  fechaIngreso?: dayjs.Dayjs;
  fechaVencimiento?: dayjs.Dayjs;
  codigoLote?: string;
  facturaProveedor?: string;
  cantidadIngresada?: number;
  descripcion?: string | null;
  producto?: IProducto;
}

export const defaultValue: Readonly<ILote> = {};

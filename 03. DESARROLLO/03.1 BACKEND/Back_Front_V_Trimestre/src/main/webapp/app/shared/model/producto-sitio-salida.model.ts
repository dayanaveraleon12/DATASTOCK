import { IProductoSitio } from 'app/shared/model/producto-sitio.model';
import { ISalida } from 'app/shared/model/salida.model';

export interface IProductoSitioSalida {
  id?: number;
  productoSitio?: IProductoSitio;
  salida?: ISalida;
}

export const defaultValue: Readonly<IProductoSitioSalida> = {};

import { EstadoRegistro } from 'app/shared/model/enumerations/estado-registro.model';

export interface ICategoria {
  id?: number;
  nombre?: string;
  estadoCategoria?: keyof typeof EstadoRegistro;
}

export const defaultValue: Readonly<ICategoria> = {};

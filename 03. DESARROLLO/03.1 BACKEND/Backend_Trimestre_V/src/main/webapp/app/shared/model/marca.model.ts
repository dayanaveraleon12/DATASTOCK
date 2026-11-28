import { EstadoRegistro } from 'app/shared/model/enumerations/estado-registro.model';

export interface IMarca {
  id?: number;
  marca?: string;
  estadoMarca?: keyof typeof EstadoRegistro;
}

export const defaultValue: Readonly<IMarca> = {};

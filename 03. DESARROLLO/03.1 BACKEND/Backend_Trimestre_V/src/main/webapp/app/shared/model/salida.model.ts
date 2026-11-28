import dayjs from 'dayjs';

import { ICuentaSitio } from 'app/shared/model/cuenta-sitio.model';
import { IMotivoSalida } from 'app/shared/model/motivo-salida.model';

export interface ISalida {
  id?: number;
  fechaCarga?: dayjs.Dayjs;
  nombreExcel?: string;
  archivoExcel?: string;
  cantidadASacar?: number;
  respaldoImagen?: string | null;
  observaciones?: string | null;
  cuentaSitio?: ICuentaSitio;
  motivoSalida?: IMotivoSalida;
}

export const defaultValue: Readonly<ISalida> = {};

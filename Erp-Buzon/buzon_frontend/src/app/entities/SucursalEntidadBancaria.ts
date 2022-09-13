import { EntidadBancaria } from './EntidadBancaria';
import {Departamento} from './Departamento';

export class SucursalEntidadBancaria {
  idSucursal: number;
  direccion: string;
  telefono: string;
  nombreAgencia: string;
  entidadbancaria: EntidadBancaria;
  departamento: Departamento;
}

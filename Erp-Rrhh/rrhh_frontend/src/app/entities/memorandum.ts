import { CondicionLaboral } from './condicionlaboral';
import { Empleado } from './empleado';
import { TipoMemorandum } from './tipomemorandum';

export class Memorandum {

    idMemorandum: number;
    fechaRegistro: Date;
    fechaRecepcion: Date;
    nroMemorandum: string;
    nombreArchivo: string;
    resumen: string;

    tipoMemorandum: TipoMemorandum;
    empleado: Empleado;
    condicionLaboral: CondicionLaboral;

    memorandumActivo?: boolean;
    cerrado?: boolean;
}

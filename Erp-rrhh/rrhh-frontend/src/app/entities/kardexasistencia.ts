import { Empleado } from './empleado';

export class KardexAsistencia {

    idKardexAsistencia: number;
    fecha: Date;
    hora: Date;
    estadoRegistro: Boolean;

    empleado: Empleado;
}
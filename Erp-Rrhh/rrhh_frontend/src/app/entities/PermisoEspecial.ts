import { Justificacion } from './Justificacion';

export class PermisoEspecial extends Justificacion {

    aprobadoRrhh: Boolean;
    aprobadoSuperior: Boolean;
    estadoRegistro: Boolean;
    fechaCreacion: Date;
    fechaModificacion: Date;
    hostCreacion: String;
    hostModificacion: String;
    usuarioCreacion: String;
    usuarioModificacion: String;

}
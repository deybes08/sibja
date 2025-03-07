import { Justificativo } from "./Justificativo";

export class Compensacion {

    idCompensacion: number;
    fecha: Date;
    horaInicio: Date;
    horaFin: Date;

    justificativo: Justificativo;
    
    /**************AUDITORIA**************************/
    estadoRegistro: boolean;    
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    
    usuarioModificacion: string;    
    fechaModificacion: Date;    
    hostModificacion: string;
}
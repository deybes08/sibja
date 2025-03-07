import { PersonnelEmployee } from "./PersonnelEmployee";
import { TipoBoleta } from "./TipoBoleta";

export class Justificativo {
    idJustificativo: number;
    fechaInicio: Date;
    fechaFin: Date;
    horaInicio: Date;
    horaFin: Date;
    motivo: string;
    estado: string;

    personnelEmployee: PersonnelEmployee;
    tipoBoleta: TipoBoleta;

    /**************AUDITORIA**************************/
    estadoRegistro: boolean;    
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    usuarioModificacion: string;    
    fechaModificacion: Date;    
    hostModificacion: string;
}
import { CentroSalud } from "./CentroSalud";

export class AsignacionCentroSalud {

    idAsignacionCentrosalud: number;
    activo: Boolean;

    centroSalud: CentroSalud;

    /********************AUDITORIA********************************/
    estadoRegistro: Boolean;    
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    
    usuarioModificacion: string;    
    fechaModificacion: Date;    
    hostModificacion: string;
}
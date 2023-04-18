import { Medico } from './medico';


export class DocumentoAsignacion {

    idDocumentoAsignacion: number;
    nroDocumentoAsignacion: string;
    fechaAsignacion: Date;
    activo: boolean;

    medico: Medico;

    // Campos auditoria
    estadoRegistro: Boolean;    
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    
    usuarioModificacion: string;
    fechaModificacion: Date;    
    hostModificacion: string;
}
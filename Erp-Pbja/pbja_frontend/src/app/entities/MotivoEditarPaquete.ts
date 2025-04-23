import { PaqueteHabiltiadoSuppvHistorico } from "./PaqueteHabiltiadoSuppvHistorico";

export class MotivoEditarPaquete {
    
    idEdicionPaquete: number;
    motivo: string;
    paquete: PaqueteHabiltiadoSuppvHistorico

    // TODO Auditoria paquete postgres frontend
    estadoRegistro: boolean;
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    usuarioModificacion: string;
    fechaModificacion: Date;
    hostModificacion: string;
}
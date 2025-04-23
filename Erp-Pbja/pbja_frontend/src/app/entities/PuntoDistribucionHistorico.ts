export class PuntoDistribucionHistorico {

    idPuntoDistribucionHistorico: number;
    direccion: string;
    nombre: string;
    
    // TODO Auditoria punto distribucion historico frontend
    estadoRegistro: boolean;
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;

    usuarioModificacion: string;
    fechaModificacion: Date;
    hostModificacion: string;
}
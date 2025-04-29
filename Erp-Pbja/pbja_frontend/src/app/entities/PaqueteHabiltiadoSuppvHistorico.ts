import { Departamento } from "./departamento";
import { PersonaSuppvHistoricoPostgres } from "./PersonaSuppvHistoricoPostgres";
import { PuntoDistribucionHistorico } from "./PuntoDistribucionHistorico";
import { TipoArea } from "./suppv/TipoArea";

export class PaqueteHabiltiadoSuppvHistorico {

    idPaqueteHabilitado: number;
    seguimiento: string;
    mesGestacion: string;
    fechaEntrega: Date;
    nroFormulario: string;
    nroPaquete: number;
    tomo: number;

    tipoArea: TipoArea;
    persona: PersonaSuppvHistoricoPostgres;
    departamento: Departamento;
    puntoDistribucionHistorico: PuntoDistribucionHistorico;

    // TODO Auditoria persona postgres frontend 
    estadoRegistro: boolean;
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    usuarioModificacion: string;
    fechaModificacion: Date;
    hostModificacion: string;
}
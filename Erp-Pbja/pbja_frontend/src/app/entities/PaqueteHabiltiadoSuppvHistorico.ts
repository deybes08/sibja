import { Municipio } from "./municipio";
import { PersonaSuppvHistoricoPostgres } from "./PersonaSuppvHistoricoPostgres";
import { PuntoDistribucionHistorico } from "./PuntoDistribucionHistorico";
import { TipoArea } from "./suppv/TipoArea";

export class PaqueteHabiltiadoSuppvHistorico {

    idPaqueteHabilitado: number;
    seguimiento: string;
    mesGestacion: string;
    fechaEntrega: Date;
    mesHabilitacion: string;
    nroFormulario: string;
    nroPaquete: number;

    tipoArea: TipoArea;
    persona: PersonaSuppvHistoricoPostgres;
    municipio: Municipio;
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
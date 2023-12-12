import { PaqueteHabilitadoDTO } from "../suppv/paqueteHabilitadoDTO";

export class ResponseActividadBeneficiaria {

    code: string;
    message: string;
    state: string;
    actividadBeneficiara: PaqueteHabilitadoDTO[];
}
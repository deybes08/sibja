import { AsignacionCentroSalud } from "./AsignacionCentroSalud";
import { ControlSubsidio } from "./ControlSubsidio";

export class PaqueteHabilitado {
    idPaqueteHabilitado: number;
    numeroFormularioSuppv: string;
    numeroPaquete: number;
    fechaVigente: string;
    
    controlSubsidio: ControlSubsidio;
    asignacionCentroSalud: AsignacionCentroSalud;
}
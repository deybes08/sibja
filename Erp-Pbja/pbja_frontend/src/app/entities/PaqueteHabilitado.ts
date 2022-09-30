import { AsignacionCentroSalud } from "./AsignacionCentroSalud";
import { ControlSubsidio } from "./ControlSubsidio";

export class PaqueteHabilitado {
    idPaqueteHabilitado: number;
    numeroFormularioSuppv: string;
    numeroPaquete: number;
    fechaVigente: Date;
    
    controlSubsidio: ControlSubsidio;
    asignacionCentroSalud: AsignacionCentroSalud;
}
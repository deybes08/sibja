import { ControlSubsidio } from "./ControlSubsidio";
import { Paquete } from "./paquete";

export class PaqueteHabilitado {
    idPaqueteHabilitado: number;
    numeroFormularioSuppv: string;
    numeroPaquete: number;
    
    paquete: Paquete;
    controlSubsidio: ControlSubsidio;
}
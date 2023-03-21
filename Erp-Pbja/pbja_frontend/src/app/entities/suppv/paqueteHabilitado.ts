import { AsignacionCentroSalud } from './../asignacionCentroSalud';
import { ControlSubsidio } from './controlSubsidio';


export class PaqueteHabilitado {
    idPaqueteHabilitado: number;
    numeroFormularioSuppv: string;
    numeroPaquete: number;
    fechaVigente: string;
    
    controlSubsidio: ControlSubsidio;
    asignacionCentroSalud: AsignacionCentroSalud;
}
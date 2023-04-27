import { AsignacionCentroSalud } from './../asignacionCentroSalud';
import { ControlSubsidio } from './controlSubsidio';
import { TipoPaquete } from './tipoPaquete';

export class PaqueteHabilitado {
    idPaqueteHabilitado: number;
    numeroPaquete: number;
    fechaVigente: string;    
    controlSubsidio: ControlSubsidio;
    asignacionCentroSalud: AsignacionCentroSalud;
    tipoPaquete: TipoPaquete;
}
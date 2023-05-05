import { AsignacionCentroSalud } from './../asignacionCentroSalud';
import { ControlSubsidio } from './controlSubsidio';
import { TipoArea } from './tipoArea';

export class PaqueteHabilitado {

    idPaqueteHabilitado: number;
    numeroPaquete: number;
    fechaVigente: string;    
    controlSubsidio: ControlSubsidio;
    asignacionCentroSalud: AsignacionCentroSalud;
    tipoArea: TipoArea;
    fechaDesde: Date;
    fechaHasta: Date;
}
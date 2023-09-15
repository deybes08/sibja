import { CentroSalud } from '../centroSalud';
import { AsignacionCentroSalud } from './../asignacionCentroSalud';
import { ControlSubsidio } from './controlSubsidio';
import { TipoArea } from './TipoArea';

export class PaqueteHabilitado {

    idPaqueteHabilitado: number;
    numeroPaquete: number;
    fechaVigente: string;    
    controlSubsidio: ControlSubsidio;
    asignacionCentroSalud: AsignacionCentroSalud;
    tipoArea: TipoArea;
    fechaDesde: Date;
    fechaHasta: Date;
    idCentroSaludExterno:number;
}
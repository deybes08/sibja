import { CondicionLaboral } from './condicionlaboral';
import { TipoContrato } from './tipocontrato';

export class Contrato extends CondicionLaboral{
    fechaCreacion: Date;
    fechaInicio: Date;
    fechaFin: Date;
    nroContrato: string;

    tipoContrato: TipoContrato;
}
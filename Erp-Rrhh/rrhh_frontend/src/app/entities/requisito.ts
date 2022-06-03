import { Gestion } from './gestion';
import { Parametricas } from './parametricas';

export class Requisito extends Parametricas{

    fechaInicio: Date;
    fechaFin: Date;

    gestion: Gestion;
}
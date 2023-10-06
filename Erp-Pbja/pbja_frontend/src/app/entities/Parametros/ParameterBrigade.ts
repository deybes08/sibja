import { Gestion } from "../bja/Gestion";
import { TipoActivida } from "../brigadas/TipoActividad";
import { Departamento } from "../departamento";

export class ParameterBrigade {
    departamento: Departamento;
    gestion: Gestion;
    mes: string;
    tipoActividad: TipoActivida;
    pagina: number;
}
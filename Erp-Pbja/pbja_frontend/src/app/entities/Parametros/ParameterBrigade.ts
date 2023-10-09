import { Gestion } from "../bja/Gestion";
import { TipoActividad } from "../brigadas/TipoActividad";
import { Departamento } from "../departamento";

export class ParameterBrigade {
    departamento: Departamento;
    gestion: Gestion;
    mes: string;
    tipoActividad: TipoActividad;
    pagina: number;
}
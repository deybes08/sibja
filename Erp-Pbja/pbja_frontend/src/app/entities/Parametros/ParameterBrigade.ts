import { Gestion } from "../bja/Gestion";
import { Departamento } from "../departamento";

export class ParameterBrigade {
    departamento: Departamento;
    gestion: Gestion;
    mes: string;
    tipo: string;
    pagina: number;
}
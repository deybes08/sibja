import { Gestion } from "../bja/Gestion";

export class ActivacionSubsidio {

    idActivacionSubsidio: number;
    mes: string;
    descripcionActivacion: string;
    fechaInicial: Date;
    fechaFinal: Date;
    estado: string;
    diasRegistroMedico: number;
    diasRevision: number;

    gestion: Gestion;
}
import { AsignacionTitularSuppv } from "../entities/AsignacionTitularSuppv";
import { Beneficiario } from "../entities/beneficiario";

export class TutorSubsidioAsignados {
    tipoPersona: string;
    beneficiario: Beneficiario;
    asignacionSuppv: AsignacionTitularSuppv[];
}
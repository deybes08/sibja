import { Beneficiario } from "./beneficiario";
import { TipoBeneficiario } from "./TipoBeneficiario";

export class BeneficiarioCondicion {
    idBeneficiarioCondicion: number;
    tipoBeneficiario: TipoBeneficiario;
    beneficiario: Beneficiario;
    estado: boolean;
}
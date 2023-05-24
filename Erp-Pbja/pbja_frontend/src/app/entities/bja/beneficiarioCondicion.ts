import { Beneficiario } from './beneficiario';
import { TipoBeneficiario } from './../suppv/tipoBeneficiario';


export class BeneficiarioCondicion {
    idBeneficiarioCondicion: number;
    tipoBeneficiario: TipoBeneficiario;
    beneficiario: Beneficiario;
    estadoRegistro: boolean;
}
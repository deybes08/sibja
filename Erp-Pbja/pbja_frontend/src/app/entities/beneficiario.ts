import { Pais } from "./Pais";
import { Persona } from "./persona";

export class Beneficiario extends Persona{

    codigoBeneficiario: string;
    
    defuncion: boolean;
    tipo: string;
    idAnterior: number;

    tipoMigrado: string;
    idBeneficiarioMigrado: number;
    codigoUnicoMigrado: number;
    
    pais: Pais;
}

import { Pais } from "./Pais";
import { Persona } from "./persona";

export class Beneficiario extends Persona{

    codigoBeneficiario: string;
    
    defuncion: boolean;

    tipoMigrado: string;
    idBeneficiarioMigrado: number;
    codigoUnicoMigrado: number;
    
    pais: Pais;
    pioc: boolean;
}

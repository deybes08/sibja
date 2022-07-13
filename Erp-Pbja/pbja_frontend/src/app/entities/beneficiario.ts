import { Persona } from "./persona";

export class Beneficiario extends Persona{

    codigoBeneficiario: string;
    
    defuncion: boolean;
    pais: string;  
    tipo: string;
    idAnterior: number;  
}

import { ControlesBeneficiarioDTO } from "./controlesBeneficiarioDTO";
import { ControlesObservadosDTO } from "./controlesObservadosDTO";

export class CorresponsabilidadesBeneficiarioDTO {

    id: number; 
    fechaInscripcion: Date;
    codigoBeneficiario: string;
    fechaUltimaMenstruacion: Date;
    fechaNacimiento: Date;
    nombreCompleto: string;
    idEstablecimiento: number;
    establecimiento: string
    tipo: string;
 
    controlesActivadosPagados: ControlesBeneficiarioDTO[];
    controlesObservados: ControlesObservadosDTO[];             
}

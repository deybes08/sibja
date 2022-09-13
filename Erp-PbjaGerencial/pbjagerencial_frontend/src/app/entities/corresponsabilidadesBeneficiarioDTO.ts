import { ControlesBeneficiarioDTO } from "./controlesBeneficiarioDTO";
import { ControlesObservadosDTO } from "./controlesObservadosDTO";

export class CorresponsabilidadesBeneficiarioDTO {

    id: number; 
    fechaRegistro: Date;
    codigoBeneficiario: string;
    fechaUltimaMenstruacion: Date;
    fechaUltimoParto: Date;
    nombreCompleto: string;
    idEstablecimiento: number;
    establecimiento: string
    tipo: string;
 
    controlesActivadosPagados: ControlesBeneficiarioDTO[];
    controlesObservados: ControlesObservadosDTO[]; 
}

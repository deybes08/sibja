import { ControlesBeneficiarioDTO } from "./controlesBeneficiarioDTO";
import { ControlesObservadosDTO } from "./controlesObservadosDTO";

export class CorresponsabilidadesBeneficiarioDTO {

    id: number; 
    fechaInscripcion: Date;
    codigoBeneficiario: string;
    fechaUltimaMenstruacion: Date;
    fechaUltimoParto: Date;
    fechaSalidaPrograma: Date;
    numeroEmbarazo: number;
    tipo: string;
 
    controlesActivados: ControlesBeneficiarioDTO[];
    controlesPagados: ControlesBeneficiarioDTO[];
    controlesObservados: ControlesObservadosDTO[];
}

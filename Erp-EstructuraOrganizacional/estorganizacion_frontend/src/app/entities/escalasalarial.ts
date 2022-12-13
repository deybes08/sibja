import { GenerateBaseOptions } from 'rxjs/internal/observable/generate';
import { Categoria } from './categoria';
import { FuenteFinanciamiento } from './fuentefinanciamiento';
import { Gestion } from './gestion';
import { OrganoFinanciador } from './organofinanciador';

export class EscalaSalarial{

    idEscalaSalarial: number;
    fechaInicio: Date;
    fechaFin: Date;
    denominacion: string;
    estado: string;
    eventual: boolean;

    gestion: Gestion;
    organoFinanciador: OrganoFinanciador;
    propio: boolean;
}

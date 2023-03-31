import { FilePersonal } from './filepersonal';
import { OrganigramaDetalle } from './organigramadetalle';

export class CondicionLaboral{

    idCondicionLaboral: number;
    tipo: string;
    estado: Boolean;
    filePersonal: FilePersonal;
    organigramaDetalle: OrganigramaDetalle;
    fechaIngreso: Date;
    rutaResplado?: string;
    motivoFinalizacion: string;
    fechaFin: Date;
}

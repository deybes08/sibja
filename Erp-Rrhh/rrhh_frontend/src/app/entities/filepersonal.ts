import { CondicionLaboral } from './condicionlaboral';

export class FilePersonal{

    idFilePersonal: number;
    fechaCreacion: Date;
    condicionLaboral: CondicionLaboral;
    rutaRespaldoPdf?: string;
}

import { Genero } from './genero';
import { TipoDocumento } from './tipodocumento';
import { Usuario } from './usuario';

export class Persona {

    idpersona: number;
    nroDocumento: string;
    complemento: string;
    nombres: string;
    primerApellido: string;
    segundoApellido: string;
    genero: Genero;
    correoElectronico: string;
    foto: string;
    type_class: string;

    tipoDocumento: TipoDocumento;
 
}

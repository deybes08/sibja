import { Genero } from './Genero';
import { TipoDocumento } from './tipodocumento';
import { Usuario } from './usuario';

export class Persona {

    idpersona: number;
    nroDocumento: number;
    complemento: string;
    nombres: string;
    primerApellido: string;
    segundoApellido: string;
    correoElectronico: string;
    foto: string;

    genero: Genero;
    tipoDocumento: TipoDocumento;

    usuario: Usuario;
}

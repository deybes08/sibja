import { TipoDocumento } from './tipodocumento';
import { Usuario } from './usuario';

export class Persona {

    idpersona: number;
    nroDocumento: number;
    complemento: string;
    nombres: string;
    primerApellido: string;
    segundoApellido: string;
    genero: number;
    correoElectronico: string;
    usuario: Usuario;
    foto: string;
    tipoDocumento: TipoDocumento;
}

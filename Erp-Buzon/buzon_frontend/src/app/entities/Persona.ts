import { TipoDocumento } from './TipoDocumento';
import { Usuario } from './Usuario';

export class Persona {

    idpersona: number;
    nroDocumento: number;
    complemento: string;
    nombres: string;
    primerApellido: string;
    segundoApellido: string;
    genero: number;
    correoElectronico: string;
    foto: string;

    tipoDocumento: TipoDocumento;
    usuario: Usuario;
}

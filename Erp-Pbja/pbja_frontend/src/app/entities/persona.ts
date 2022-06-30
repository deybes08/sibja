import { Genero } from './genero';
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

    telefono: number;
    celular: number;
    direccion: string;
    fechaNacimiento: Date;
    tipoSangre: string;
    extension: string;

    genero: Genero;
    tipoDocumento: TipoDocumento;

    usuario: Usuario;
}

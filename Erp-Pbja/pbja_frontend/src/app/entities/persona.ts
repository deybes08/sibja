import { Genero } from './genero';
import { TipoDocumento } from './tipodocumento';
import { TipoDocumentoSegip } from './TipoDocumentoSegip';
import { Usuario } from './usuario';

export class Persona {

    idpersona: number;
    nroDocumento: string;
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
    tercerApellido: string;

    genero: Genero;
    tipoDocumento: TipoDocumento;
    tipoDocumentoSegip: TipoDocumentoSegip;

    usuario: Usuario;
}

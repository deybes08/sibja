import { Persona } from './Persona';

export class Empleado extends Persona {

    telefono: number;
    celular: number;
    direccion: string;
    fechaNacimiento: Date;
    tipoSangre: string;
    extension: string;
    codigo: number;
}

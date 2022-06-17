import { FilePersonal } from './filepersonal';
import { Oficina } from './oficina';
import { Persona } from './persona';

export class Empleado extends Persona{
    
    codigo: number;

    filePersonal: FilePersonal;
    oficina: Oficina;
}
import { MotivoDesbancarizacion } from "../entities/MotivoDesbancarizacion";
import { Departamento } from "../entities/departamento";

export class DataDesbancarizacionDto {
    
    hojaDeRuta: String;
    nroDocumento: String;
    tipo: String;
    departamento: Departamento;
    motivo: MotivoDesbancarizacion;
    fechaSolicitud: Date;
}
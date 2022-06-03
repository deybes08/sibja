import { AsignacionRedsaludCentrosalud } from "./AsignacionRedsaludCentrosalud";
import { Empleado } from "./empleado";
import { Municipio } from "./Municipio";

export class Medico extends Empleado {
    
    matriculaColegioMedico: string;

    municipio: Municipio;
}
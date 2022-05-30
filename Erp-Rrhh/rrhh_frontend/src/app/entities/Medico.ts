import { AsignacionRedsaludCentrosalud } from "./AsignacionRedsaludCentrosalud";
import { Empleado } from "./empleado";

export class Medico extends Empleado {
    
    matriculaColegioMedico: string;

    asignacionRedsaludCentrosalud: AsignacionRedsaludCentrosalud;
}
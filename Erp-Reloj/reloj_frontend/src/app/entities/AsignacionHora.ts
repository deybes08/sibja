import { HoraIngreso } from "./HoraIngreso";
import { PersonnelEmployee } from "./PersonnelEmployee";

export class AsignacionHora {

    idAsignacionHora: number;
    fechaInicio: Date;
    fechaFin: Date;
    estado: boolean;

    horaIngreso: HoraIngreso;
    personnelEmployee: PersonnelEmployee;
}
import { CentroSalud } from "./centro-salud";
import { RedSalud } from "./red-salud";

export class AsignacionRedSaludCentroSalud {

    idAsignacionRedsaludCentrosalud: number;
    fechaRegistro: Date;
    estado: boolean;

    centroSalud: CentroSalud;
    redSalud: RedSalud;
}
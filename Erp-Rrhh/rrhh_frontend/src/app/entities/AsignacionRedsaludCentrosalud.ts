
import { CentroSalud } from "./centro-salud";
import { RedSalud } from "./red-salud";

export class AsignacionRedsaludCentrosalud {

    idAsignacionRedsaludCentrosalud: number;
    fechaRegistro: Date;
    estado: boolean;

    centroSalud: CentroSalud;
    redSalud: RedSalud;
}
import { Municipio } from "./municipio";
import { RedSalud } from "./red-salud";

export class AsignacionRedsaludMunicipio {

    idAsignacionRedsaludMunicipio: number;
    fechaRegistro: Date;
    estado: Boolean;

    municipio: Municipio;
    redSalud: RedSalud;
}
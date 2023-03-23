import { Time } from "@angular/common";
import { PaqueteHabilitado } from "./paqueteHabilitado";
import { PuntoDistribucionSedem } from "./puntoDistribucionSedem";

export class EntregaPaquete {
    idEntregaPaquete: number;
    fechaEntrega: string;
    horaEntrega: string;

    nroDistribucion: number;
    entregadoBrigada: boolean;
    
    paqueteHabilitado: PaqueteHabilitado;
    puntoDistribucionSedem: PuntoDistribucionSedem;
}
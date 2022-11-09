import { Time } from "@angular/common";
import { PaqueteHabilitado } from "./PaqueteHabilitado";
import { PuntoDistribucionSedem } from "./PuntoDistribucionSedem";

export class EntregaPaquete {
    idEntregaPaquete: number;
    fechaEntrega: string;
    horaEntrega: string;

    nroDistribucion: number;
    entregadoBrigada: boolean;
    
    paqueteHabilitado: PaqueteHabilitado;
    puntoDistribucionSedem: PuntoDistribucionSedem;
}
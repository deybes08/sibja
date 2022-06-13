import { Time } from "@angular/common";
import { PaqueteHabilitado } from "./PaqueteHabilitado";
import { PuntoDistribucionSedem } from "./PuntoDistribucionSedem";

export class EntregaPaquete {
    idEntregaPaquete: number;
    fechaEntrega: Date;
    horaEntrega: Time;
    
    paqueteHabilitado: PaqueteHabilitado;
    puntoDistribucionSedem: PuntoDistribucionSedem;
}
//import { DireccionAdministrativa } from './direccionadministrativa';

import { Time } from '@angular/common';

export interface Marcados {
    idmarcados: number;
    nrodocumentoempleado: string;
    ipmarcadorbiometrico: string;
    fecha: Date;
    hora: Time;
}
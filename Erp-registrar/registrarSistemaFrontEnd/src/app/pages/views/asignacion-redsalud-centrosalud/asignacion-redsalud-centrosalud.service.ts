import { Injectable } from '@angular/core';
import { host } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class AsignacionRedsaludCentrosaludService {

  private host=`${host}/api/asignar_redsalud_centrosalud`;

  constructor() { }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { AsignacionRedsaludCentrosalud } from '../../../entities/AsignacionRedsaludCentrosalud';
import { RedSalud } from '../../../entities/red-salud';

@Injectable({
  providedIn: 'root'
})
export class AsignacionRedsaludCentrosaludService {

  private host=`${environment.host_registrarSistema}/api/asignacionRedsaludCentrosalud`;

  constructor(private http: HttpClient) { }

  getAsignacionByRedSalud(redSalud: RedSalud): Observable<AsignacionRedsaludCentrosalud[]> {
    return this.http.get<AsignacionRedsaludCentrosalud[]>(`${this.host}/activos/${redSalud.idRedSalud}`);
  }
}

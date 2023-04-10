import { AsignacionCentroSalud } from '../../../../entities/asignacionCentroSalud';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class CentroSaludService {

  private host = `${environment.host_registrarSistema}/api/centroSalud`;

  constructor(private http: HttpClient) { }

  getCentrosSaludAsignadosMedico(): Observable<any> {
    return this.http.get<any>(`${this.host}/centrosAsignadosMedico`);
  }

}

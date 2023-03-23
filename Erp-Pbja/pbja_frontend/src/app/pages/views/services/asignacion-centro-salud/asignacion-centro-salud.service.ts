import { AsignacionCentroSalud } from './../../../../entities/asignacionCentroSalud';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AsignacionCentroSaludService {

  private host = `${environment.host_rrhh}/api/asignacionCentroSalud`;

  constructor(private http: HttpClient) { }

  getCentrosSaludByUsuario(): Observable<AsignacionCentroSalud[]> {
    return this.http.get<AsignacionCentroSalud[]>(`${this.host}/asignadoMedico`);
  }

  getMedicoByCentrosSalud(documentoMedico: string, codigoEstablecimiento: string): Observable<AsignacionCentroSalud[]> {
    return this.http.get<AsignacionCentroSalud[]>(`${this.host}/BuscaMedicoCentrosSalud/${documentoMedico}/${codigoEstablecimiento}`);
  }
}

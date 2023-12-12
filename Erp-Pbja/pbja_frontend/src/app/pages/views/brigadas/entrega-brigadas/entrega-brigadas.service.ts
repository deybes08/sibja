import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Actividad } from '../../../../entities/brigadas/actividad';
import { Observable } from 'rxjs';
import { ResponseActividad } from '../../../../entities/Dto/ResponseActividad';
import { ResponseActividadBeneficiaria } from '../../../../entities/Dto/ResponseActividadBeneficiaria';

@Injectable({
  providedIn: 'root'
})
export class EntregaBrigadasService {

  private host = `${environment.hostServicioSedem}/api/v1`;

  constructor(private http: HttpClient) { }

  getBrigada(codigoMunicipio: string, mes: number, gestion: string): Observable<ResponseActividad> {
    return this.http.get<ResponseActividad>(`${this.host}/actividad/${codigoMunicipio}/${mes}/${gestion}`);
  }

  getDetailBrigada(id: number): Observable<ResponseActividadBeneficiaria> {
    return this.http.get<ResponseActividadBeneficiaria>(`${this.host}/actividadBeneficiaria/${id}`);
  }
}

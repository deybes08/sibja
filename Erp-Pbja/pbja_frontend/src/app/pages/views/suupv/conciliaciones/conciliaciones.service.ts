import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ConciliacionesService {

  private host = `${environment.host}/api/conciliacion`;
  
  constructor(private http: HttpClient) { }

  //http://localhost:8789/app-suppv/api/reportesSuppv/reportePaquetesHabilitados/2023-01-01/2023-01-10/pdf/2/164
  getActa(gestion:number, mes:number, idDepartamento:number): Observable<any> {
    return this.http.get<any>(`${this.host}/acta/${gestion}/${mes}/${idDepartamento}`, httpOptionsPDF);
  }
}

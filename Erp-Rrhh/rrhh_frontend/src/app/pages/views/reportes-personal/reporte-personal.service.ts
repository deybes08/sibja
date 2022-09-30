import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {Observable, throwError} from 'rxjs';
import {HttpClient} from '@angular/common/http';
import {ParametrosReporte} from '../../../parametros/ParametrosReporte';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReportePersonalService {

  private host = `${environment.host}/api/reportePersonal`;

  private hostUo = `${environment.host_eo}/api/uo`;


  constructor(private http: HttpClient) { }
 
  getReportePersonal(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}`, parametrosReporte, httpOptionsPDF);
  }

  getReporteePersonalExcel(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/excel`, parametrosReporte, httpOptionsPDF);
  }

  getUnidadesOrganizacionales(id: number): Observable<any> {
    return this.http.get<any>(`${this.hostUo}/da/${id}`);
  }

 }

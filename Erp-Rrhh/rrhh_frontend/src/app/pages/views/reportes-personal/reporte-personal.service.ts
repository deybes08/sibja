import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {Observable, throwError} from 'rxjs';
import {HttpClient} from '@angular/common/http';
import {ParametrosReportePersonal} from '../../../parametros/ParamentrosReportePersonal';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReportePersonalService {

  private host = `${environment.host}/api/reportePersonal`;

  private hostUo = `${environment.host_eo}/api/uo`;


  constructor(private http: HttpClient) { }
 
  getReportePersonal(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReporteePersonalExcel(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/excel`, parametrosReportePersonal, httpOptionsPDF);
  }

  getUnidadesOrganizacionales(id: number): Observable<any> {
    return this.http.get<any>(`${this.hostUo}/da/${id}`);
  }

 }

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
 
  getReportePersonalMedico(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/medico`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReportePersonalMedicoExcel(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/medico-excel`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReportePersonalAdministrativo(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/administrativo`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReportePersonalAdministrativoExcel(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/administrativo-excel`, parametrosReportePersonal, httpOptionsPDF);
  }

  getUnidadesOrganizacionales(): Observable<any> {
    return this.http.get<any>(`${this.hostUo}/asignados/porDepto`);
  }

  getUnidadesOrganizacionalesCompleto(): Observable<any> {
    return this.http.get<any>(`${this.hostUo}/asignados/porDeptoCompleto`);
  }

  getAllUnidadesOrganizacionales(id: number): Observable<any> {
    return this.http.get<any>(`${this.hostUo}/`);
  }

  getReportePersonal(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReportePersonalExcel(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/excel`, parametrosReportePersonal, httpOptionsPDF);
  }  

  getUnidadesInfraestructura(id: number): Observable<any> {
    return this.http.get<any>(`${this.hostUo}/inf/${id}`);
  }

  getReportePersonalAcefalias(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/reporteAcefalias`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReportePersonalAcefaliasExcel(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/reporteAcefalias/excel`, parametrosReportePersonal, httpOptionsPDF);
  }  

  getReportePersonalAcefaliasMunicipios(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/reporteAcefaliasMunicipios`, parametrosReportePersonal, httpOptionsPDF);
  }

  getReportePersonalAcefaliasMunicipiosExcel(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/reporteAcefaliasMunicipios/excel`, parametrosReportePersonal, httpOptionsPDF);
  }  

  getReportePersonalAdministrativoComision(parametrosReportePersonal: ParametrosReportePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/administrativo/comisiones`, parametrosReportePersonal, httpOptionsPDF);
  }
  
 }

import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteSuppvService {

  private host = `${environment.host}/api/reportesSuppv`;
  
  constructor(private http: HttpClient) { }

  getReportePaquetes(desde:string, hasta:string, tipo:string, idDepartamento:number, idMunicipio:number): Observable<any> {
    return this.http.get<any>(`${this.host}/reportePaquetesHabilitados/${desde}/${hasta}/${tipo}/${idDepartamento}/${idMunicipio}`, httpOptionsPDF);
  }

  getReportePaquetesSedem(desde:string, hasta:string, tipo:string, idDepartamento:number, idMunicipio:number): Observable<any> {
    return this.http.get<any>(`${this.host}/paquetesSedem/${desde}/${hasta}/${tipo}/${idDepartamento}/${idMunicipio}`, httpOptionsPDF);
  }

  getReportePaquetesEntregados(desde:string, hasta:string, tipo:string, idDepartamento:number, idMunicipio:number): Observable<any> {
    return this.http.get<any>(`${this.host}/reportePaquetesEntregados/${desde}/${hasta}/${tipo}/${idDepartamento}/${idMunicipio}`, httpOptionsPDF);
  }

  getReportePaquetesEntregadosSedem(desde:string, hasta:string, tipo:string, idDepartamento:number, idMunicipio:number): Observable<any> {
    return this.http.get<any>(`${this.host}/paquetesEntregadosSedem/${desde}/${hasta}/${tipo}/${idDepartamento}/${idMunicipio}`, httpOptionsPDF);
  }
}

import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReportesService {

  private host = `${environment.host_appReloj}/api/reporte`;
  
  constructor(private http: HttpClient) { }

  getReporteAsistenciaScP(empCode: string, fechaInicio: string, fechaFin: string): Observable<any> {
    return this.http.get<any>(`${this.host}/asistencia/scp/${empCode}/${fechaInicio}/${fechaFin}`, httpOptionsPDF);
  }

  getReporteAsistenciaSP(empCode: string, fechaInicio: string, fechaFin: string): Observable<any> {
    return this.http.get<any>(`${this.host}/asistencia/sp/${empCode}/${fechaInicio}/${fechaFin}`, httpOptionsPDF);
  }

  getReporteAsistenciaCB(empCode: string, fechaInicio: string, fechaFin: string): Observable<any> {
    return this.http.get<any>(`${this.host}/asistencia/cb/${empCode}/${fechaInicio}/${fechaFin}`, httpOptionsPDF);
  }

  getReporteAsistenciaTO(empCode: string, fechaInicio: string, fechaFin: string): Observable<any> {
    return this.http.get<any>(`${this.host}/asistencia/to/${empCode}/${fechaInicio}/${fechaFin}`, httpOptionsPDF);
  }

  getReporteAsistenciaNacional(empCode: string, fechaInicio: string, fechaFin: string): Observable<any> {
    return this.http.get<any>(`${this.host}/asistencia/nacional/${empCode}/${fechaInicio}/${fechaFin}`, httpOptionsPDF);
  }
}

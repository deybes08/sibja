import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { httpOptionsPDF } from '../../../config/constantes';
import { ParametrosReporte } from '../../../entities/parametrosReporte';

@Injectable({
  providedIn: 'root'
})
export class SuppvService {

  private host = `${environment.host}/api/suppv`;
  
  constructor(private http: HttpClient) { }

  getNuevosPaquetesHabilitadosSuppv(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/nuevosPaquetesHabilitados`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getSeguimientoPaquetesHabilitadosSuppv(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoPaquetesHabilitados`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
  
  getSeguimientoPaquetesHabilitadosEntregados(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoPaquetesHabilitadosEntregados`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
  /*Excel bruto*/

  getNuevosPaquetesHabilitadosSuppvExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/nuevosPaquetesHabilitadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getSeguimientoPaquetesHabilitadosSuppvExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoPaquetesHabilitadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getSeguimientoPaquetesHabilitadosEntregadosExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoPaquetesHabilitadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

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

  getseguimientoPaquetesHabilitadosEntregados(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoPaquetesHabilitadosEntregados`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getMujeresGestantesHablitadas(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/mujeresGestantesHabilitadas`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);  
      })
    );
  }

  getPaquetesHabilitadosSuppv(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/paquetesHabilitados`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getPaquetesEntregados(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/paquetesEntregados`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getMontoInversionPaquetesHabilitadosEntregados(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/montoInversionPaquetesHabilitadosEntregados`,parametrosReporte,httpOptionsPDF).pipe(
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

  getMujeresGestantesHablitadasExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/mujeresGestantesHablitadasExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getPaquetesHabilitadosSuppvExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/paquetesHabilitadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getPaquetesEntregadosExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/paquetesEntregadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getMontoInversionPaquetesHabilitadosEntregadosExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/montoInversionPaquetesHabilitadosEntregadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
  getSeguimientoPaquetesHabilitadosEntregadosExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoPaquetesHabilitadosEntregadosExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

}

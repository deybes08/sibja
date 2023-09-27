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
export class ActivacionService {

private host = `${environment.host}/api/activacion`;
  
  constructor(private http: HttpClient) { }

  getTipoActivacion(tipo:string, gestion:string): Observable<any> {
      return this.http.get<any>(`${this.host}/tipoActivacion/${tipo}/${gestion}`);
  }

  getMesActivacion(gestion:string): Observable<any> {
    return this.http.get<any>(`${this.host}/mesActivacion/${gestion}`);
  }

  getGestionActivacion(): Observable<any> {
    return this.http.get<any>(`${this.host}/gestionActivacion`);
  }

  getObservacionActivacion(idactivacion:number): Observable<any> {
    return this.http.get<any>(`${this.host}/observacionActivacion/${idactivacion}`);
  }

  getObservacionesPorActivacion(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/observacionesActivacion`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getSeguimientoObsAtendidasDepto(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObsAtendidasDepto`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getSeguimientoObsAtendidasRedSalud(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObsAtendidasRedSalud`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getMontoAdeudadoEstablecimientoDepto(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/montoAdeudadoEstablecimientoDepto`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getMontoAdeudadoEstablecimientoRedSalud(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/montoAdeudadoEstablecimientoRedSalud`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getSeguimientoObservacionActivacion(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObservacionAct`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getdetalleActivacionBeneficiario(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/detalleActivacionBeneficiario`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getSeguimientoObsAtendidasResumenGeneral(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObsAtendidasResumenGeneral`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  getSeguimientoObsResumenGeneral(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObsResumenGeneral`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
        })
    );
  }

  /*Excel bruto*/

  getSeguimientoObsActivacionExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObsActivacionExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getMontoAdeudadoEstablecimientoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/montoAdeudadoEstablecimientoExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getSeguimientoObservacionActivacionExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/seguimientoObservacionActivacionExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getDetalleActivacionBeneficiarioExcel(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/detalleActivacionBeneficiarioExcel`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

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
export class MonitoreoPagoService {

    private host = `${environment.host}/api/monitoreoPagos`;
  
    constructor(private http: HttpClient) { }
  
    getMonitoreoPagoNacional(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/nacional`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoDepartamento(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/departamento`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoProvincia(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/provincia`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoMunicipio(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/municipio`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoRedSalud(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/redSalud`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoEstablecimiento(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/establecimiento`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoMedico(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/medico`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    /*Excel bruto*/

    getMonitoreoPagoNacionalExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/nacionalExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoDepartamentoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/departamentoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoProvinciaExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/provinciaExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoMunicipioExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/municipioExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoRedSaludExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/redSaludExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoEstablecimientoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/establecimientoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getMonitoreoPagoMedicoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/medicoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

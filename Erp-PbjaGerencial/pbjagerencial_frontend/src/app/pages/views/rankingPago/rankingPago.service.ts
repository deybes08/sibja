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
export class RankingPagoService {

    private host = `${environment.host}/api/rankingPagos`;
  
    constructor(private http: HttpClient) { }
  
    getRankingPagoNacional(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/nacional`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoDepartamento(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/departamento`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoProvincia(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/provincia`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoMunicipio(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/municipio`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoRedSalud(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/redSalud`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoEstablecimiento(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/establecimiento`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoMedico(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/medico`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    /*Excel bruto*/

    getRankingPagoNacionalExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/nacionalExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoDepartamentoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/departamentoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoProvinciaExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/provinciaExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoMunicipioExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/municipioExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoRedSaludExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/redSaludExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoEstablecimientoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/establecimientoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getRankingPagoMedicoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/medicoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

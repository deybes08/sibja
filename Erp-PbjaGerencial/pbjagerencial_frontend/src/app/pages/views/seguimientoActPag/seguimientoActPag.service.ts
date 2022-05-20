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
export class SeguimientoActPagService {

  private host = `${environment.host}/api/seguimientoActPag`;
  
    constructor(private http: HttpClient) { }
  
    getSeguimientoActPagGeneral(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/general`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagDepartamento(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/departamento`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagProvincia(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/provincia`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagMunicipio(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/municipio`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagRedSalud(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/redSalud`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagEstablecimiento(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/establecimiento`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagMedico(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/medico`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    /*Excel bruto*/

    getSeguimientoActPagGeneralExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/generalExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagDepartamentoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/departamentoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagProvinciaExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/provinciaExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagMunicipioExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/municipioExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagRedSaludExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/redSaludExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagEstablecimientoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/establecimientoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getSeguimientoActPagMedicoExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/medicoExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

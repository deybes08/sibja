import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Compensacion } from '../../../entities/Compensacion';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';

import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class CompensacionService {

  private host = `${environment.host_appReloj}/api/compensacion`;
  
    constructor(private http: HttpClient) { }
  
    getAllCompensacion(): Observable<Compensacion[]> {
      return this.http.get<Compensacion[]>(this.host);
    }

    getDetalleById(id: number): Observable<Compensacion[]> {
      return this.http.get<Compensacion[]>(`${this.host}/detalle/${id}`);
    }

    getDetalleByIdSP(id: number): Observable<Compensacion[]> {
      return this.http.get<Compensacion[]>(`${this.host}/sp/detalle/${id}`);
    }

    getDetalleByIdScP(id: number): Observable<Compensacion[]> {
      return this.http.get<Compensacion[]>(`${this.host}/scp/detalle/${id}`);
    }

    getDetalleByIdCB(id: number): Observable<Compensacion[]> {
      return this.http.get<Compensacion[]>(`${this.host}/cb/detalle/${id}`);
    }

    getDetalleByIdTO(id: number): Observable<Compensacion[]> {
      return this.http.get<Compensacion[]>(`${this.host}/to/detalle/${id}`);
    }
  
    createCompensacion(compensacion: Compensacion): Observable<any> {
      return this.http.post<any>(this.host, compensacion).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createCompensacionSP(compensacion: Compensacion): Observable<any> {
      return this.http.post<any>(`${this.host}/sp`, compensacion).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createCompensacionScP(compensacion: Compensacion): Observable<any> {
      return this.http.post<any>(`${this.host}/scp`, compensacion).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createCompensacionCB(compensacion: Compensacion): Observable<any> {
      return this.http.post<any>(`${this.host}/cb`, compensacion).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createCompensacionTO(compensacion: Compensacion): Observable<any> {
      return this.http.post<any>(`${this.host}/to`, compensacion).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
  
    updateCompensacion(compensacion: Compensacion): Observable<any> {
      return this.http.put<any>(`${this.host}/${compensacion.idCompensacion}`, compensacion).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Editar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
  
    deleteCompensacion(compensacion: Compensacion): Observable<any> {
      return this.http.delete<any>(`${this.host}/${compensacion.idCompensacion}`).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Eliminar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
}

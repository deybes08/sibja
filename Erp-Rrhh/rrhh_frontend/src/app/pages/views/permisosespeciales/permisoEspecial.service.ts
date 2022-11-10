import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { PermisoEspecial } from '../../../entities/PermisoEspecial';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class PermisoEspecialService {

  private host = `${environment.host}/api/permisoEspecial`;

  constructor(private http: HttpClient) { }

  getAllPermisoEspecial(mes: number): Observable<any> {
    return this.http.get<any>(`${this.host}/mes/${mes}`);
  }

  getAllPermisoEspecialAtendidos(): Observable<any> {
    return this.http.get<any>(`${this.host}/atendidos`);
  }

  createPermisoEspecial(permisoEspecial): Observable<any> {
    return this.http.post<any>(`${this.host}`, permisoEspecial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deletePermisoEspecial(permisoEspecial: PermisoEspecial): Observable<any> {
    return this.http.delete<any>(`${this.host}/${permisoEspecial.idJustificacion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePermiso(permisoEspecial, id): Observable<any> {
    return this.http.put<any>(`${this.host}/${id}`, permisoEspecial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getReportePermisoEspecial(id:number): Observable<any> {
    return this.http.get<any>(`${this.host}/reporte/${id}`, httpOptionsPDF);
  }

  getAllPermisoEspecialporTipo(tipo: string, inicio:string, fin:string): Observable<any> {
    return this.http.get<any>(`${this.host}/revision/${tipo}/${inicio}/${fin}`);
  }

  revisarPermisoEspecial(permisoEspecial, id): Observable<any> {
    return this.http.put<any>(`${this.host}/autorizar/${id}`, permisoEspecial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

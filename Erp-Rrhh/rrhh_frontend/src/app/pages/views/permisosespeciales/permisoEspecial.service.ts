import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { PermisoEspecial } from '../../../entities/PermisoEspecial';


@Injectable({
  providedIn: 'root'
})
export class PermisoEspecialService {

  private host = `${environment.host_registrarSistema}/api/permisoEspecial`;

  constructor(private http: HttpClient) { }

  getAllPermisoEspecial(page: number): Observable<any> {
    return this.http.get<PermisoEspecial>(`${this.host}/page/${page}`).pipe(
      tap((response: any) => {
        (response.content as PermisoEspecial[]).forEach(permisoEspecial => {});
      }), map((response: any) => {
        (response.content as PermisoEspecial[]).map(permisoEspecial => {
          return permisoEspecial;
        });
        return response;
      }), tap(response => {
        (response.content as PermisoEspecial[]).forEach(permisoEspecial => {});
      })
    );
  }

  createPermisoEspecial(permisoEspecial: PermisoEspecial): Observable<any> {
    return this.http.post<any>(`${this.host}`, permisoEspecial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }


}

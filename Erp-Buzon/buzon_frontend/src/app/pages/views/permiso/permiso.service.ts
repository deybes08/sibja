import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {Permiso} from '../../../entities/permiso';
import {environment} from '../../../../environments/environment';
import {catchError} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class PermisoService {

  private host = `${environment.host_registrarSistema}/api/permiso`;

  constructor(private http: HttpClient) {
  }

  getAllPermiso(): Observable<Permiso[]> {
    return this.http.get<Permiso[]>(`${this.host}`);
  }

  getPermiso(idpermiso: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idpermiso}`);
  }

  createPermiso(permiso: Permiso): Observable<any> {
    return this.http.post<any>(this.host, permiso).pipe(
      catchError(e => {
        if (e.status == 400) {
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updatePermiso(permiso: Permiso): Observable<any> {
    return this.http.put<any>(`${this.host}/${permiso.idpermiso}`, permiso).pipe(
      catchError(e => {
        if (e.status == 400) {
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deletePermiso(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  /*usuario permisos*/
  getPermisosNoAsignados(idusuario: number): Observable<Permiso[]> {
    return this.http.get<Permiso[]>(`${this.host}/noasignados/${idusuario}`);
  }

  getPermisosAsignados(idusuario: number): Observable<Permiso[]> {
    return this.http.get<Permiso[]>(`${this.host}/asignados/${idusuario}`);
  }
}

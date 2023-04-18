import {HttpClient} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {environment} from '../../../../environments/environment';
import {Rol} from '../../../entities/rol';

@Injectable({
  providedIn: 'root'
})
export class RolService {

  private host = `${environment.host_registrarSistema}/api/rol`;

  constructor(private http: HttpClient) {
  }


  getAllRol(): Observable<Rol[]> {
    return this.http.get<Rol[]>(this.host);
  }

  getAll(rol: string): Observable<Rol[]> {
    return this.http.get<Rol[]>(`${this.host}/buscar/${rol}`);
  }

  createRol(rol: Rol): Observable<any> {
    return this.http.post<any>(`${this.host}`, rol).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateRol(rol: Rol): Observable<any> {
    return this.http.put<any>(`${this.host}/${rol.idrol}`, rol).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteRol(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  /*rolsubmenu*/
  createRolMenu(rol: number, submenu: number): Observable<any> {
    return this.http.post<any>(this.host + '/rolmenu/' + rol, submenu).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteRolMenu(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/rolmenu/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  /*permisos rol*/
  getRolNoAsignados(idpermiso: number, idsistema: number): Observable<Rol[]> {
    return this.http.get<Rol[]>(`${this.host}/noasignados/${idpermiso}/${idsistema}`);
  }

  getRolAsignados(idpermiso: number, idsistema: number): Observable<Rol[]> {
    return this.http.get<Rol[]>(`${this.host}/asignados/${idpermiso}/${idsistema}`);
  }
}

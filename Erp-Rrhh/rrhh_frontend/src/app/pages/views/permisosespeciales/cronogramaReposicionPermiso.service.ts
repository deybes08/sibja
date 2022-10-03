import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { CronogramaReposicionPermiso } from '../../../entities/CronogramaReposicionPermiso';


@Injectable({
  providedIn: 'root'
})
export class CronogramaReposicionPermisoService {

  private host = `${environment.host}/api/cronogramaReposicionPermiso`;

  constructor(private http: HttpClient) { }

  getAllCronograma(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`);
  }

  createCronograma(CronogramaReposicionPermiso): Observable<any> {
    return this.http.post<any>(`${this.host}`, CronogramaReposicionPermiso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCronogramaReposicion(cronogramaReposicion: CronogramaReposicionPermiso): Observable<any> {
    return this.http.delete<any>(`${this.host}/${cronogramaReposicion.idCronograma}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }


}
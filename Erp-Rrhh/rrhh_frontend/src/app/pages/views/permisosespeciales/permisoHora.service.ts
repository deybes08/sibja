import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';


@Injectable({
  providedIn: 'root'
})
export class PermisoHoraService {

  private host = `${environment.host}/api/permisoHora`;

  constructor(private http: HttpClient) { }

  getAllPermisoHora(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`);
  }

  createPermisoHora(permisoEspecial): Observable<any> {
    return this.http.post<any>(`${this.host}`, permisoEspecial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }


}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Modalidad } from '../../../entities/Modalidad';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class ModalidadService {

  private host=`${environment.host}/api/modalidad`;

  constructor(private http: HttpClient) { }

  getModalidadesActivos(): Observable<Modalidad[]> {
    return this.http.get<Modalidad[]>(`${this.host}/activos`);
  }

  getFindModalidad(page: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as Modalidad[]).forEach(modalidad => {});
      }),
      map((response: any) => {
        (response.content as Modalidad[]).map(modalidad => {
          return modalidad;
        });
        return response;
      }),
      tap(response => {
        (response.content as Modalidad[]).forEach(modalidad => {});
      })
    );
  };

  createModalidad(modalidad: Modalidad): Observable<any> {
    return this.http.post<any>(`${this.host}`, modalidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateModalidad(modalidad: Modalidad): Observable<any> {
    return this.http.put<any>(`${this.host}/${modalidad.idParametrica}`, modalidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteModalidad(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

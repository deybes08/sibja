import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { EdadGestacional } from '../../../../entities/suppv/EdadGestacional';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class EdadGestacionalService {

  private host=`${environment.host}/api/edadGestacional`;

  constructor(private http: HttpClient) { }

  getAllEdadGestacionalActivos(page: number, idTipoEdadGestacional: number, buscar: String): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${buscar}/${idTipoEdadGestacional}`).pipe(
      tap((response: any) => {
        (response.content as EdadGestacional[]).forEach(edadGestacional => {});
      }),
      map((response: any) => {
        (response.content as EdadGestacional[]).map(edadGestacional => {
          return edadGestacional;
        });
        return response;
      }),
      tap(response => {
        (response.content as EdadGestacional[]).forEach(edadGestacional => {});
      })
    );
  };

  createEdadGestacional(edadGestacional: EdadGestacional): Observable<any> {
    return this.http.post<any>(`${this.host}`, edadGestacional).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateEdadGestacional(edadGestacional: EdadGestacional): Observable<any> {
    return this.http.put<any>(`${this.host}/${edadGestacional.idParametrica}`, edadGestacional).pipe(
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

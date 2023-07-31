import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { Actividad } from '../../../../entities/brigadas/actividad';
@Injectable({
  providedIn: 'root'
})
export class ActividadService {

  private host = `${environment.host}/api/actividad`;

  constructor(private http: HttpClient) { }

  getAllActividad(): Observable<Actividad[]> {
    return this.http.get<Actividad[]>(this.host);
  }

  // getAllActividadFilter(page: number, buscar: string): Observable<any> {
  //   return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
  //     tap((response: any) => {
  //       (response.content as Actividad[]).forEach(causa => {});
  //     }),
  //     map((response: any) => {
  //       (response.content as Actividad[]).map(causa => {
  //         return causa;
  //       });
  //       return response;
  //     }),
  //     tap(response => {
  //       (response.content as Actividad[]).forEach(causa => {});
  //     })
  //   );
  // }

  getActividadId(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateActividad(actividad: Actividad): Observable<any> {
    return this.http.put<any>(`${this.host}/${actividad.idActividad}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteActividad(actividad: Actividad): Observable<any> {
    return this.http.delete<any>(`${this.host}/${actividad.idActividad}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createActividad(actividad: Actividad): Observable<any> {
    return this.http.post<any>(`${this.host}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
  
}

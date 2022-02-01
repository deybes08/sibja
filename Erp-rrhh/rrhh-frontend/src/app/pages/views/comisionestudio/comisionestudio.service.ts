import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { ComisionEstudio } from '../../../entities/comisionestudio';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class ComisionestudioService {

  private host = `${host_local}/api/comisionEstudio`;
  
  constructor(private http: HttpClient) { }

  getAllComisionEstudio(): Observable<ComisionEstudio[]> {
    return this.http.get<ComisionEstudio[]>(this.host);
  }

  getAllComisionEstudioByFilePersonal(page: number, idFilePersonal: number): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as ComisionEstudio[]).forEach(comisionEstudio => {});
      }),
      map((response: any) => {
        (response.content as ComisionEstudio[]).map(comisionEstudio => {
          return comisionEstudio;
        });
        return response;
      }),
      tap(response => {
        (response.content as ComisionEstudio[]).forEach(comisionEstudio => {});
      })
    );
  }

  createComisionEstudio(comisionEstudio: ComisionEstudio): Observable<any> {
    return this.http.post<any>(this.host, comisionEstudio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateComisionEstudio(comisionEstudio: ComisionEstudio): Observable<any> {
    return this.http.put<any>(`${this.host}/${comisionEstudio.idJustificacion}`, comisionEstudio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteComisionEstudio(comisionEstudio: ComisionEstudio): Observable<any> {
    return this.http.delete<any>(`${this.host}/${comisionEstudio.idJustificacion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

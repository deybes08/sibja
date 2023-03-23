import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Institucion } from '../../../entities/institucion';

@Injectable({
  providedIn: 'root'
})
export class InstitucionService {

  private host = `${environment.host}/api/institucion`;
  
  constructor(private http: HttpClient) { }

  getFindInsitucion(page: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as Institucion[]).forEach(modalidad => {});
      }),
      map((response: any) => {
        (response.content as Institucion[]).map(modalidad => {
          return modalidad;
        });
        return response;
      }),
      tap(response => {
        (response.content as Institucion[]).forEach(modalidad => {});
      })
    );
  };

  getAllInstitucion(): Observable<Institucion[]> {
    return this.http.get<Institucion[]>(this.host);
  }

  getAllInstitucionCentroFormacion(): Observable<Institucion[]> {
    return this.http.get<Institucion[]>(`${this.host}/centroFormacion`);
  }

  createInstitucion(institucion: Institucion): Observable<any> {
    return this.http.post<any>(this.host, institucion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateInstucion(institucion: Institucion): Observable<any> {
    return this.http.put<any>(`${this.host}/${institucion.idInstitucion}`, institucion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteInstitucion(institucion: Institucion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${institucion.idInstitucion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

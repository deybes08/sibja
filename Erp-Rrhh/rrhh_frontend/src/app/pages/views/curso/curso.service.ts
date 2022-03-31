import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Curso } from '../../../entities/curso';

@Injectable({
  providedIn: 'root'
})
export class CursoService {

  private host = `${environment.host}/api/curso`;
  
  constructor(private http: HttpClient) { }

  getAllCursos(): Observable<Curso[]> {
    return this.http.get<Curso[]>(this.host);
  }

  createCurso(curso: Curso): Observable<any> {
    return this.http.post<any>(this.host, curso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCurso(curso: Curso): Observable<any> {
    return this.http.put<any>(`${this.host}/${curso.idCurso}`, curso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCurso(curso: Curso): Observable<any> {
    return this.http.delete<any>(`${this.host}/${curso.idCurso}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllCursoByCurso(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let tematica = parametrosBusqueda["tematica"];
    let idFilePersonal = parametrosBusqueda["idFilePersonal"];
    /*************************************************************/
    return this.http.get(`${this.host}/${page}/${tematica}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Curso[]).forEach(titulo => {});
      }),
      map((response: any) => {
        (response.content as Curso[]).map(titulo => {
          return titulo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Curso[]).forEach(titulo => {});
      })
    );
  }
}

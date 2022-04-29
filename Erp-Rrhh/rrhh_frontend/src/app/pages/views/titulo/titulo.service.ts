import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Titulo } from '../../../entities/titulo';

@Injectable({
  providedIn: 'root'
})
export class TituloService {

  private host = `${environment.host}/api/titulo`;
  
  constructor(private http: HttpClient) { }

  getAllTitulos(): Observable<Titulo[]> {
    return this.http.get<Titulo[]>(this.host);
  }

  createTitulo(titulo: Titulo): Observable<any> {
    return this.http.post<any>(this.host, titulo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTitulo(titulo: Titulo): Observable<any> {
    return this.http.put<any>(`${this.host}/${titulo.idTitulo}`, titulo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTitulo(titulo: Titulo): Observable<any> {
    return this.http.delete<any>(`${this.host}/${titulo.idTitulo}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllTituloByTitulo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let titulo = parametrosBusqueda["titulo"];
    let idFilePersonal = parametrosBusqueda["idFilePersonal"];
    /*************************************************************/
    return this.http.get(`${this.host}/${page}/${titulo}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Titulo[]).forEach(titulo => {});
      }),
      map((response: any) => {
        (response.content as Titulo[]).map(titulo => {
          return titulo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Titulo[]).forEach(titulo => {});
      })
    );
  }
}

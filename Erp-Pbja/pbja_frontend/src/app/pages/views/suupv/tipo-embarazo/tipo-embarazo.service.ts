import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoEmbarazo } from '../../../../entities/bja/tipoEmbarazo';

@Injectable({
  providedIn: 'root'
})
export class TipoEmbarazoService {

  private host = `${environment.host}/api/tipoEmbarazo`;

  constructor(private http: HttpClient) { }

  getAllTipoEmbarazo(): Observable<TipoEmbarazo[]> {
    return this.http.get<TipoEmbarazo[]>(this.host);
  }

  createTipoEmbarazo(tipoEmbarazo: TipoEmbarazo): Observable<any> {
    return this.http.post<any>(this.host, tipoEmbarazo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoEmbarazo(tipoEmbarazo: TipoEmbarazo): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoEmbarazo.idParametrica}`, tipoEmbarazo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoEmbarazo(tipoEmbarazo: TipoEmbarazo): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoEmbarazo.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getTipoEmbarazo(buscar: string, page: number): Observable<any> {

    return this.http.get<any>(`${this.host}/page/${page}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as TipoEmbarazo[]).forEach(tipoEmbarazo => {});
      }),
      map((response: any) => {
        (response.content as TipoEmbarazo[]).map(tipoEmbarazo => {
          return tipoEmbarazo;
        });
        return response;
      }),
      tap(response => {
        (response.content as TipoEmbarazo[]).forEach(tipoEmbarazo => {});
      })
    );
  }
}

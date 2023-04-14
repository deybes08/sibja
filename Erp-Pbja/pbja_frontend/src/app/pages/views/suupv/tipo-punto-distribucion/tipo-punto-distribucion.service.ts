import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoPuntoDistribucion } from '../../../../entities/suppv/tipo-punto-distribucion';

@Injectable({
  providedIn: 'root'
})
export class TipoPuntoDistribucionService {

  private host = `${environment.host}/api/tipoPuntoDistribucion`;

  constructor(private http: HttpClient) { }

  getAllTipoPuntoDistribucion(): Observable<TipoPuntoDistribucion[]> {
    return this.http.get<TipoPuntoDistribucion[]>(this.host);
  }

  getAllTipoPuntosDistribucion(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as TipoPuntoDistribucion[]).forEach(tipoPuntoDistribucion => {});
      }),
      map((response: any) => {
        (response.content as TipoPuntoDistribucion[]).map(tipoPuntoDistribucion => {
          return tipoPuntoDistribucion;
        });
        return response;
      }),
      tap(response => {
        (response.content as TipoPuntoDistribucion[]).forEach(tipoPuntoDistribucion => {});
      })
    );
  }

  createTipoPuntoDistribucion(tipoPuntoDistribucion: TipoPuntoDistribucion): Observable<any> {
    return this.http.post<any>(this.host, tipoPuntoDistribucion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoPuntoDistribucion(tipoPuntoDistribucion: TipoPuntoDistribucion): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoPuntoDistribucion.idTipoPuntoDistribucion}`, tipoPuntoDistribucion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoPuntoDistribucion(tipoPuntoDistribucion: TipoPuntoDistribucion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoPuntoDistribucion.idTipoPuntoDistribucion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

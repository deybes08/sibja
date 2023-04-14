import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from './../../../../../environments/environment';
import { TipoArea } from '../../../../entities/suppv/tipoArea';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TipoAreaService {

  private host=`${environment.host}/api/tipoArea`;

  constructor(private http: HttpClient) { }

  getAllTipoArea(): Observable<TipoArea[]> {
    return this.http.get<TipoArea[]>(this.host);
  }

  getAllTipoAreaActivos(): Observable<TipoArea[]> {
    return this.http.get<TipoArea[]>(`${this.host}/activos`);
  }

  getBuscarTipoAreaByDescripcion(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as TipoArea[]).forEach(tipoArea => {});
      }),
      map((response: any) => {
        (response.content as TipoArea[]).map(tipoArea => {
          return tipoArea;
        });
        return response;
      }),
      tap(response => {
        (response.content as TipoArea[]).forEach(TipoArea => {});
      })
    );
  }

  createTipoArea(tipoArea: TipoArea): Observable<any> {
    return this.http.post<any>(this.host, tipoArea).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoArea(tipoArea: TipoArea): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoArea.idParametrica}`, tipoArea).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoArea(tipoArea: TipoArea): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoArea.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

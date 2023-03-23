import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import swal from 'sweetalert2';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { TipoPaquete } from '../../../../entities/suppv/tipoPaquete';

@Injectable({
  providedIn: 'root'
})
export class TipoPaqueteService {

  private host = `${environment.host}/api/tipoPaquete`;

  constructor(private http: HttpClient) { }

  getAllTipoPaquete(): Observable<TipoPaquete[]> {
    return this.http.get<TipoPaquete[]>(this.host);
  }

  getAllTipoPaquetes(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as TipoPaquete[]).forEach(tipoPaquete => {});
      }),
      map((response: any) => {
        (response.content as TipoPaquete[]).map(tipoPaquete => {
          return tipoPaquete;
        });
        return response;
      }),
      tap(response => {
        (response.content as TipoPaquete[]).forEach(tipoPaquete => {});
      })
    );
  }

  createTipoPaquete(tipoPaquete: TipoPaquete): Observable<any> {
    return this.http.post<any>(this.host, tipoPaquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoPaquete(tipoPaquete: TipoPaquete): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoPaquete.idTipoPaquete}`, tipoPaquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoPaquete(tipoPaquete: TipoPaquete): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoPaquete.idTipoPaquete}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

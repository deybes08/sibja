import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { ConvenioSedem } from '../../../../entities/suppv/convenioSedem';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ConvenioSedemService {

  private host = `${environment.host}/api/convenioSedem`;

  constructor(private http: HttpClient) { }

  getAllConvenioSedem(): Observable<ConvenioSedem[]> {
    return this.http.get<ConvenioSedem[]>(this.host);
  }

  getAllConveniosSedem(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as ConvenioSedem[]).forEach(convenioSedem => {});
      }),
      map((response: any) => {
        (response.content as ConvenioSedem[]).map(convenioSedem => {
          return convenioSedem;
        });
        return response;
      }),
      tap(response => {
        (response.content as ConvenioSedem[]).forEach(convenioSedem => {});
      })
    );
  }

  createConvenioSedem(convenioSedem: ConvenioSedem): Observable<any> {
    return this.http.post<any>(this.host, convenioSedem).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateConvenioSedem(convenioSedem: ConvenioSedem): Observable<any> {
    return this.http.put<any>(`${this.host}/${convenioSedem.idConvenioSedem}`, convenioSedem).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteConvenioSedem(convenioSedem: ConvenioSedem): Observable<any> {
    return this.http.delete<any>(`${this.host}/${convenioSedem.idConvenioSedem}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

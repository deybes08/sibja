import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Reclamo } from '../../../entities/Reclamo';
import { ReclamoPuntoSedem } from '../../../entities/ReclamoPuntoSedem';
@Injectable({
  providedIn: 'root'
})
export class ReclamoSedemService {
  private host = `${environment.host}/api/reclamopuntosedem`;
  constructor(private http:HttpClient) { }
  createSedem(data: ReclamoPuntoSedem): Observable<any> {
    return this.http.post(this.host, data).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
  getAllReclamosPuntoSedem(page: number): Observable<any> {
    return this.http.get(this.host + '/page/' + page).pipe(
      tap((response: any) => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      }),
      map((response: any) => {
        (response.content as ReclamoPuntoSedem[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }),
      tap(response => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      })
    );
  }
  buscarReclamoSedem(nroDocumento: string, fechaNacimiento: string ): Observable<any> {
    return this.http.get(this.host + '/page/' + 1).pipe(
      tap((response: any) => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      }),
      map((response: any) => {
        (response.content as ReclamoPuntoSedem[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }),
      tap(response => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      })
    );
  }
}
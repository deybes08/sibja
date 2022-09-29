import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Reclamo } from '../../../entities/Reclamo';

@Injectable({
  providedIn: 'root'
})
export class ReclamoService {

  private host = `${environment.host}/api/reclamo`;
  constructor(private http:HttpClient) { }

  createFormulario(data: Reclamo): Observable<any> {
    return this.http.post(this.host, data).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllReclamos(page: number): Observable<any> {
    return this.http.get(this.host + '/page/' + page).pipe(
      tap((response: any) => {
        (response.content as Reclamo[]).forEach(reclamo => {});
      }),
      map((response: any) => {
        (response.content as Reclamo[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Reclamo[]).forEach(reclamo => {});
      })
    );
  }
  
}

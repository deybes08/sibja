import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Reclamo } from '../../../entities/Reclamo';
import { ReclamoBancaria } from '../../../entities/ReclamoBancaria';

@Injectable({
  providedIn: 'root'
})
export class ReclamoBancariaService {

  private host = `${environment.host}/api/reclamobancaria`;
  constructor(private http:HttpClient) { }

  createBancaria(data: ReclamoBancaria): Observable<any> {
    return this.http.post(this.host, data).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllReclamosBancaria(page: number): Observable<any> {
    return this.http.get(this.host + '/page/' + page).pipe(
      tap((response: any) => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      }),
      map((response: any) => {
        (response.content as ReclamoBancaria[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }),
      tap(response => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      })
    );
  }

  buscarReclamoBancaria(nroDocumento: string, fechaNacimiento: string ): Observable<any> {
    return this.http.get(this.host + '/page/' + 1).pipe(
      tap((response: any) => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      }),
      map((response: any) => {
        (response.content as ReclamoBancaria[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }),
      tap(response => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      })
    );
  }
  
}

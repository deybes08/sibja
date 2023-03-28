import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { CausaAutorizacionSubsidio } from '../../../../entities/suppv/causa-autorizacion-subsidio';

@Injectable({
  providedIn: 'root'
})
export class CausaAutorizacionSubsidioService {

  private host = `${environment.host}/api/causaAutorizacionSubsidio`;

  constructor(private http: HttpClient) { }

  getAllCausaAutorizacionSubsidio(): Observable<CausaAutorizacionSubsidio[]> {
    return this.http.get<CausaAutorizacionSubsidio[]>(this.host);
  }

  getAllCausaAutorizacionSubsidios(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as CausaAutorizacionSubsidio[]).forEach(causaAutorizacionSubsidio => {});
      }),
      map((response: any) => {
        (response.content as CausaAutorizacionSubsidio[]).map(causaAutorizacionSubsidio => {
          return causaAutorizacionSubsidio;
        });
        return response;
      }),
      tap(response => {
        (response.content as CausaAutorizacionSubsidio[]).forEach(causaAutorizacionSubsidio => {});
      })
    );
  }

  createCausaAutorizacionSubsidio(causaAutorizacionSubsidio: CausaAutorizacionSubsidio): Observable<any> {
    return this.http.post<any>(this.host, causaAutorizacionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCausaAutorizacionSubsidio(causaAutorizacionSubsidio: CausaAutorizacionSubsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/${causaAutorizacionSubsidio.idParametrica}`, causaAutorizacionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCausaAutorizacionSubsidio(causaAutorizacionSubsidio: CausaAutorizacionSubsidio): Observable<any> {
    return this.http.delete<any>(`${this.host}/${causaAutorizacionSubsidio.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

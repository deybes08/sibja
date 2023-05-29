import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Causa } from '../../../../entities/suppv/causa.';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class CausaService {

  private host = `${environment.host}/api/causa`;

  constructor(private http: HttpClient) { }

  getAllCausa(): Observable<Causa[]> {
    return this.http.get<Causa[]>(this.host);
  }

  getAllCausas(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as Causa[]).forEach(causa => {});
      }),
      map((response: any) => {
        (response.content as Causa[]).map(causa => {
          return causa;
        });
        return response;
      }),
      tap(response => {
        (response.content as Causa[]).forEach(causa => {});
      })
    );
  }

  createCausa(causa: Causa): Observable<any> {
    return this.http.post<any>(this.host, causa).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCausa(causa: Causa): Observable<any> {
    return this.http.put<any>(`${this.host}/${causa.idParametrica}`, causa).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCausa(causa: Causa): Observable<any> {
    return this.http.delete<any>(`${this.host}/${causa.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllCausaActivos(tipo:string): Observable<Causa[]> {
    return this.http.get<Causa[]>(`${this.host}/activos/${tipo}`);
  }
}

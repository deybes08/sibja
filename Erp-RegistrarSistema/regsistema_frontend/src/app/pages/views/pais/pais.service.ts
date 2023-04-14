import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Pais } from '../../../entities/Pais';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class PaisService {

  private host = `${environment.host}/api/pais`;

  constructor(private http: HttpClient) { }

  getAllPaisHabilitados(): Observable<Pais[]> {
    return this.http.get<Pais[]>(`${this.host}/habilitados`);
  }

  getFindPais(page: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as Pais[]).forEach(pais => {});
      }),
      map((response: any) => {
        (response.content as Pais[]).map(pais => {
          return pais;
        });
        return response;
      }),
      tap(response => {
        (response.content as Pais[]).forEach(pais => {});
      })
    );
  }

  createPais(pais: Pais): Observable<any> {
    return this.http.post<any>(this.host, pais).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePais(pais: Pais): Observable<any> {
    return this.http.put<any>(`${this.host}/${pais.idPais}`, pais).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

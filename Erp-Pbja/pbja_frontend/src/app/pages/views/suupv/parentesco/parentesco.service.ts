import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Parentesco } from '../../../../entities/bja/parentesco';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ParentescoService {

  private host = `${environment.host}/api/parentesco`;

  constructor(private http: HttpClient) { }

  getAllParentesco(): Observable<Parentesco[]> {
    return this.http.get<Parentesco[]>(this.host);
  }

  getAllParentescos(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as Parentesco[]).forEach(parentesco => {});
      }),
      map((response: any) => {
        (response.content as Parentesco[]).map(parentesco => {
          return parentesco;
        });
        return response;
      }),
      tap(response => {
        (response.content as Parentesco[]).forEach(parentesco => {});
      })
    );
  }

  createParentesco(parentesco: Parentesco): Observable<any> {
    return this.http.post<any>(this.host, parentesco).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateParentesco(parentesco: Parentesco): Observable<any> {
    return this.http.put<any>(`${this.host}/${parentesco.idParentesco}`, parentesco).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteParentesco(parentesco: Parentesco): Observable<any> {
    return this.http.delete<any>(`${this.host}/${parentesco.idParentesco}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

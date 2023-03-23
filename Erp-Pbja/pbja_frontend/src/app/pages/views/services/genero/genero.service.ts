import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from './../../../../../environments/environment';
import { Genero } from './../../../../entities/genero';

@Injectable({
  providedIn: 'root'
})
export class GeneroService {

  private host = `${environment.host_rrhh}/api/genero`;

  constructor(private http: HttpClient) { }

  getAllGenero(): Observable<Genero[]> {
    return this.http.get<Genero[]>(this.host);
  }

  createGenero(genero: Genero): Observable<any> {
    return this.http.post<any>(this.host, genero).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateGenero(genero: Genero): Observable<any> {
    return this.http.put<any>(`${this.host}/${genero.idParametrica}`, genero).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteGenero(genero: Genero): Observable<any> {
    return this.http.delete<any>(`${this.host}/${genero.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

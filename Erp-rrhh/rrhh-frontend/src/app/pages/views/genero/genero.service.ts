import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { Genero } from '../../../entities/genero';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class GeneroService {

  private host = `${host_local}/api/genero`;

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

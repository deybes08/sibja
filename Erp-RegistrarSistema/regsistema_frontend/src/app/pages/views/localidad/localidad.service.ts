import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Localidad } from '../../../entities/localidad';
import { Municipio } from '../../../entities/municipio';

@Injectable({
  providedIn: 'root'
})
export class LocalidadService {

  private host = `${environment.host}/api/localidad`;

  constructor(private http: HttpClient) { }

  getAllLocalidad(): Observable<Localidad[]> {
    return this.http.get<Localidad[]>(this.host);
  }

  getAllLocalidades(page: number, buscar: string, municipio: Municipio): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar + '/' + municipio.idMunicipio).pipe(
      tap((response: any) => {
        (response.content as Localidad[]).forEach(localidad => {});
      }),
      map((response: any) => {
        (response.content as Localidad[]).map(localidad => {
          return localidad;
        });
        return response;
      }),
      tap(response => {
        (response.content as Localidad[]).forEach(localidad => {});
      })
    );
  }

  createLocalidad(localidad: Localidad): Observable<any> {
    return this.http.post<any>(this.host, localidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateLocalidad(localidad: Localidad): Observable<any> {
    return this.http.put<any>(`${this.host}/${localidad.idLocalidad}`, localidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteLocalidad(localidad: Localidad): Observable<any> {
    return this.http.delete<any>(`${this.host}/${localidad.idLocalidad}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

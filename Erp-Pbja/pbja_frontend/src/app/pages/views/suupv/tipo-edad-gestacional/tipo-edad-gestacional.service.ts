import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { TipoEdadGestacional } from '../../../../entities/suppv/TipoEdadGestacional';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TipoEdadGestacionalService {

  private host=`${environment.host}/api/tipoEdadGestacional`;

  constructor(private http: HttpClient) { }

  getAllTipoEdadGestacional(): Observable<TipoEdadGestacional[]> {
    return this.http.get<TipoEdadGestacional[]>(this.host);
  }

  getAllTipoEdadGestacionalActivos(): Observable<TipoEdadGestacional[]> {
    return this.http.get<TipoEdadGestacional[]>(`${this.host}/activos`);
  }

  createTipoEdadGestacional(tipoEdadGestacional: TipoEdadGestacional): Observable<any> {
    return this.http.post<any>(this.host, tipoEdadGestacional).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoEdadGestacional(tipoEdadGestacional: TipoEdadGestacional): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoEdadGestacional.idTipoEdadGestacional}`, tipoEdadGestacional).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoEdadGestacionalBaja(tipoEdadGestacional: TipoEdadGestacional): Observable<any> {
    return this.http.put<any>(`${this.host}/baja/${tipoEdadGestacional.idTipoEdadGestacional}`, tipoEdadGestacional).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoEdadGestacionalAlta(tipoEdadGestacional: TipoEdadGestacional): Observable<any> {
    return this.http.put<any>(`${this.host}/alta/${tipoEdadGestacional.idTipoEdadGestacional}`, tipoEdadGestacional).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoEdadGestacionalDelete(tipoEdadGestacional: TipoEdadGestacional): Observable<any> {
    return this.http.put<any>(`${this.host}/delete/${tipoEdadGestacional.idTipoEdadGestacional}`, tipoEdadGestacional).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoEdadGestacional(tipoEdadGestacional: TipoEdadGestacional): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoEdadGestacional.idTipoEdadGestacional}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllTipoEdadGestacionalInactivos(): Observable<TipoEdadGestacional[]> {
    return this.http.get<TipoEdadGestacional[]>(`${this.host}/inactivos`);
  }  
}

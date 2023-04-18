import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { TipoContrato } from '../../../entities/tipocontrato';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TipocontratoService {

  private host = `${environment.host}/api/tipoContrato`;
  
  constructor(private http: HttpClient) { }

  getAllTipoContrato(): Observable<TipoContrato[]> {
    return this.http.get<TipoContrato[]>(this.host);
  }

  createTipoContrato(tipoContrato: TipoContrato): Observable<any> {
    return this.http.post<any>(this.host, tipoContrato).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoContrato(tipoContrato: TipoContrato): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoContrato.idTipoContrato}`, tipoContrato).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoContrato(tipoContrato: TipoContrato): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoContrato.idTipoContrato}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

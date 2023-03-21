import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { TipoDocumento } from './../../../../entities/tipodocumento';

@Injectable({
  providedIn: 'root'
})
export class TipoDocumentoService {

  private host = `${environment.host_rrhh}/api/tipodocumento`;

  constructor(private http: HttpClient) { }

  getAllTipoDocumentos(): Observable<TipoDocumento[]> {
    return this.http.get<TipoDocumento[]>(this.host);
  }

  createTipoDocumento(tipoDocumento: TipoDocumento): Observable<any> {
    return this.http.post<any>(this.host, tipoDocumento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoDocumento(tipoDocumento: TipoDocumento): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoDocumento.idTipoDocumento}`, tipoDocumento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoDocumento(tipoDocumento: TipoDocumento): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoDocumento.idTipoDocumento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

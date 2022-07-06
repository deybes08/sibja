import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { TipoDocumentoSegip } from '../../../entities/TipoDocumentoSegip';

@Injectable({
  providedIn: 'root'
})
export class TipoDocumentoSegipService {

  private host = `${environment.host_rrhh}/api/tipoDocumentoSegip`;

  constructor(private http: HttpClient) { }

  getAllTipoDocumentoSegip(): Observable<TipoDocumentoSegip[]> {
    return this.http.get<TipoDocumentoSegip[]>(this.host);
  }

  createTipoDocumentoSegip(tipoDocumentoSegip: TipoDocumentoSegip): Observable<any> {
    return this.http.post<any>(this.host, tipoDocumentoSegip).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoDocumentoSegip(tipoDocumentoSegip: TipoDocumentoSegip): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoDocumentoSegip.idParametrica}`, tipoDocumentoSegip).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoDocumentoSegip(tipoDocumentoSegip: TipoDocumentoSegip): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoDocumentoSegip.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

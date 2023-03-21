import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { formatdatepicker } from './../../../../config/constantes';
import { environment } from './../../../../../environments/environment';
import { DetalleCausa } from './../../../../entities/suppv/detalleCausa';

@Injectable({
  providedIn: 'root'
})
export class DetalleCausaService {

  private host = `${environment.host}/api/detalleCausa`;

  constructor(private http: HttpClient) { }

  formatdatepicker = formatdatepicker;

  getAllDetalleCausa(): Observable<DetalleCausa[]> {
    return this.http.get<DetalleCausa[]>(this.host);
  }

  createDetalleCausa(detalleCausa: DetalleCausa): Observable<any> {
    return this.http.post<any>(this.host, detalleCausa).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDetalleCausa(detalleCausa: DetalleCausa): Observable<any> {
    return this.http.put<any>(`${this.host}/${detalleCausa.idDetalleCausa}`, detalleCausa).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteDetalleCausa(detalleCausa: DetalleCausa): Observable<any> {
    return this.http.delete<any>(`${this.host}/${detalleCausa.idDetalleCausa}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDetalleCausa(detalleCausa: DetalleCausa): Observable<any> {
    return this.http.get<any>(`${this.host}/${detalleCausa.idDetalleCausa}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDetalleCausaPorSubsidio(idSubsidio: number): Observable<any> {
    return this.http.get<any>(`${this.host}/subsidio/${idSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

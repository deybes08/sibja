import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { DetalleAutorizacionTitularSubsidio } from '../../../entities/DetalleAutorizacionTitularSubsidio';

@Injectable({
  providedIn: 'root'
})
export class DetalleAutorizacionTitularSubsidioService {

  private host = `${environment.host}/api/detalleAutorizacionTitularSubsidio`;

  constructor(private http: HttpClient) { }

  getAllDetalleAutorizacionTitularSubsidio(): Observable<DetalleAutorizacionTitularSubsidio[]> {
    return this.http.get<DetalleAutorizacionTitularSubsidio[]>(this.host);
  }

  createDetalleAutorizacionTitularSubsidio(detalleAutorizacionTitularSubsidio: DetalleAutorizacionTitularSubsidio): Observable<any> {
    return this.http.post<any>(this.host, detalleAutorizacionTitularSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDetalleAutorizacionTitularSubsidio(detalleAutorizacionTitularSubsidio: DetalleAutorizacionTitularSubsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/${detalleAutorizacionTitularSubsidio.idDetalleAutorizacionTitularSubsidio}`, detalleAutorizacionTitularSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteDetalleAutorizacionTitularSubsidio(detalleAutorizacionTitularSubsidio: DetalleAutorizacionTitularSubsidio): Observable<any> {
    return this.http.delete<any>(`${this.host}/${detalleAutorizacionTitularSubsidio.idDetalleAutorizacionTitularSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDetalleAutorizacionTitularSubsidio(detalleAutorizacionTitularSubsidio: DetalleAutorizacionTitularSubsidio): Observable<any> {
    return this.http.get<any>(`${this.host}/${detalleAutorizacionTitularSubsidio.idDetalleAutorizacionTitularSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al consultar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDetalleAutorizacionTitularSubsidioPorIdSubsidioAndIdTitular(idsubsidio: number, idtitular: number): Observable<any> {
    return this.http.get<any>(`${this.host}/subsidioTitular/${idsubsidio}/${idtitular}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al consultar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

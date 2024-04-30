import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { MotivoDesbancarizacion } from '../../../entities/MotivoDesbancarizacion';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class MotivoDesbancarizacionService {

  private host = `${environment.host}/api/motivoDesbancarizacion`;

  constructor(private http: HttpClient) { }

  getAllMotivoDesbancarizacion(): Observable<MotivoDesbancarizacion[]> {
    return this.http.get<MotivoDesbancarizacion[]>(this.host);
  }

  getAllMotivoEstadoTrue(): Observable<MotivoDesbancarizacion[]> {
    return this.http.get<MotivoDesbancarizacion[]>(`${this.host}/activos`);
  }

  getFindMotivoDesbacarizacion(buscar: String): Observable<MotivoDesbancarizacion[]> {
    return this.http.get<MotivoDesbancarizacion[]>(`${this.host}/busqueda/${buscar}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createMotivoDesbancarizacion(motivoDesbancarizacion: MotivoDesbancarizacion): Observable<any> {
    return this.http.post<any>(this.host, motivoDesbancarizacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateMotivoDesbancarizacion(motivoDesbancarizacion: MotivoDesbancarizacion): Observable<any> {
    return this.http.put<any>(`${this.host}/${motivoDesbancarizacion.idParametrica}`, motivoDesbancarizacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteMotivoDesbancarizacion(motivoDesbancarizacion: MotivoDesbancarizacion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${motivoDesbancarizacion.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

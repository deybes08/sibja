import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { DetalleHora } from '../../../entities/DetalleHora';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { HoraIngreso } from '../../../entities/HoraIngreso';

@Injectable({
  providedIn: 'root'
})
export class DetalleHoraService {

  private host = `${environment.host_appReloj}/api/detalleHora`;

  constructor(private http: HttpClient) { }

  getAllDetalleHora(): Observable<DetalleHora[]> {
    return this.http.get<DetalleHora[]>(this.host);
  }

  getAllDetalleHoraByHoraIngreso(idHorarioIngreso: number): Observable<DetalleHora[]> {
    return this.http.get<DetalleHora[]>(`${this.host}/detalle/${idHorarioIngreso}`);
  }

  createDetalleHora(detalleHora: DetalleHora): Observable<any> {
    return this.http.post<any>(this.host, detalleHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDetalleHora(detalleHora: DetalleHora): Observable<any> {
    return this.http.put<any>(`${this.host}/${detalleHora.idDetalleHora}`, detalleHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteDetalleHora(detalleHora: DetalleHora): Observable<any> {
    return this.http.delete<any>(`${this.host}/${detalleHora.idDetalleHora}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

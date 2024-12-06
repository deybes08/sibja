import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { HoraIngreso } from '../../../entities/HoraIngreso';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class HoraIngresoService {

  private host = `${environment.host_appReloj}/api/horaIngreso`;

  constructor(private http: HttpClient) { }

  getAllHoraIngreso(): Observable<HoraIngreso[]> {
    return this.http.get<HoraIngreso[]>(this.host);
  }

  getAllHoraIngresoActivo(): Observable<HoraIngreso[]> {
    return this.http.get<HoraIngreso[]>(`${this.host}/activos`);
  }

  createHoraIngreso(horaIngreso: HoraIngreso): Observable<any> {
    return this.http.post<any>(this.host, horaIngreso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateHoraIngreso(horaIngreso: HoraIngreso): Observable<any> {
    return this.http.put<any>(`${this.host}/${horaIngreso.idHorarioIngreso}`, horaIngreso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteHoraIngreso(horaIngreso: HoraIngreso): Observable<any> {
    return this.http.delete<any>(`${this.host}/${horaIngreso.idHorarioIngreso}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

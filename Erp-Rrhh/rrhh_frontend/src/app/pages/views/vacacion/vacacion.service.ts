import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Vacacion } from '../../../entities/vacacion';

@Injectable({
  providedIn: 'root'
})
export class VacacionService {

  private host = `${environment.host}/api/vacacion`;

  constructor(private http: HttpClient) { }

  getAllVacacion(): Observable<Vacacion[]> {
    return this.http.get<Vacacion[]>(this.host);
  }

  createVacacion(vacacion: Vacacion): Observable<any> {
    return this.http.post<any>(this.host, vacacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateVacacion(vacacion: Vacacion): Observable<any> {
    return this.http.put<any>(`${this.host}/${vacacion.idJustificacion}`, vacacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteVacacion(vacacion: Vacacion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${vacacion.idJustificacion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getFilePersonal(empleado: Empleado): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(`${this.host}/filepersonal/${empleado.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

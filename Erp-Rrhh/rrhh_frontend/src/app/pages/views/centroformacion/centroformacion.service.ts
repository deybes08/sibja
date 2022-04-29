import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { CentroFormacion } from '../../../entities/centroformacion';

@Injectable({
  providedIn: 'root'
})
export class CentroformacionService {

  private host = `${environment.host}/api/centroformacion`;
  
  constructor(private http: HttpClient) { }

  getAllCentroFormacion(): Observable<CentroFormacion[]> {
    return this.http.get<CentroFormacion[]>(this.host);
  }

  createCentroFormacion(centroFormacion: CentroFormacion): Observable<any> {
    return this.http.post<any>(this.host, centroFormacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCentroFormacion(centroFormacion: CentroFormacion): Observable<any> {
    return this.http.put<any>(`${this.host}/${centroFormacion.idCentroFormacion}`, centroFormacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCentroFormacion(centroFormacion: CentroFormacion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${centroFormacion.idCentroFormacion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

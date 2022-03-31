import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';

@Injectable({
  providedIn: 'root'
})
export class FuentefinanciamientoService {

  private host = `${environment.host}/api/fuenteFinanciamiento`;
  
  constructor(private http: HttpClient) { }

  getAllFuenteFinanciamiento(): Observable<FuenteFinanciamiento[]> {
    return this.http.get<FuenteFinanciamiento[]>(this.host);
  }

  createFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<any> {
    return this.http.post<any>(this.host, fuenteFinanciamiento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<any> {
    return this.http.put<any>(`${this.host}/${fuenteFinanciamiento.idFuenteFinanciamiento}`, fuenteFinanciamiento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<any> {
    return this.http.delete<any>(`${this.host}/${fuenteFinanciamiento.idFuenteFinanciamiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

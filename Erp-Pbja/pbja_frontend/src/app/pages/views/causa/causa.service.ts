import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Causa } from '../../../entities/causa.';

@Injectable({
  providedIn: 'root'
})
export class CausaService {

  private host = `${environment.host}/api/causa`;

  constructor(private http: HttpClient) { }

  getAllCausa(): Observable<Causa[]> {
    return this.http.get<Causa[]>(this.host);
  }

  createCausa(causa: Causa): Observable<any> {
    return this.http.post<any>(this.host, causa).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCausa(causa: Causa): Observable<any> {
    return this.http.put<any>(`${this.host}/${causa.idCausa}`, causa).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCausa(causa: Causa): Observable<any> {
    return this.http.delete<any>(`${this.host}/${causa.idCausa}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { Requisito } from '../../../entities/requisito';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class RequisitoService {

  private host = `${host_local}/api/requisito`;

  constructor(private http: HttpClient) { }

  getAllRequisito(): Observable<Requisito[]> {
    return this.http.get<Requisito[]>(this.host);
  }

  createRequisito(requisito: Requisito): Observable<any> {
    return this.http.post<any>(this.host, requisito).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateRequisito(requisito: Requisito): Observable<any> {
    return this.http.put<any>(`${this.host}/${requisito.idParametrica}`, requisito).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteRequisito(requisito: Requisito): Observable<any> {
    return this.http.delete<any>(`${this.host}/${requisito.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

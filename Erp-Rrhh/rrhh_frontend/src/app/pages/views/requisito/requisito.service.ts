import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Gestion } from '../../../entities/gestion';
import { Requisito } from '../../../entities/requisito';

@Injectable({
  providedIn: 'root'
})
export class RequisitoService {

  private host = `${environment.host}/api/requisito`;

  constructor(private http: HttpClient) { }

  getAllRequisito(): Observable<Requisito[]> {
    return this.http.get<Requisito[]>(this.host);
  }

  getRequisitoByGestionSinAsignar(gestion: Gestion): Observable<Requisito[]> {
    return this.http.get<Requisito[]>(`${this.host}/sinAsignar/${gestion.idGestion}`);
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

  getAllRequisitoByDescripcion(buscar: String, page: number): Observable<any> {
    return this.http.get<Requisito[]>(`${this.host}/${page}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as Requisito[]).forEach(requisito => {});
      }),
      map((response: any) => {
        (response.content as Requisito[]).map(requisito => {
          return requisito;
        });
        return response;
      }),
      tap(response => {
        (response.content as Requisito[]).forEach(requisito => {});
      })
    );
  }
}

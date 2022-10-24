import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Oficina } from '../../../entities/oficina';
import { Piso } from '../../../entities/piso';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class OficinaService {

  private host = `${environment.host}/api/oficina`;

  constructor(private http: HttpClient) { }

  getAllOficinas(): Observable<Oficina[]> {
    return this.http.get<Oficina[]>(this.host);
  }

  createOficina(oficina: Oficina): Observable<any> {
    return this.http.post<any>(this.host, oficina).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateOficina(oficina: Oficina): Observable<any> {
    return this.http.put<any>(`${this.host}/${oficina.idOficina}`, oficina).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteOficina(oficina: Oficina): Observable<any> {
    return this.http.delete<any>(`${this.host}/${oficina.idOficina}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllOficinaByPiso(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idPiso = parametrosBusqueda["idPiso"];
    /*************************************************************/
    return this.http.get(`${this.host}/${page}/${idPiso}`).pipe(
      tap((response: any) => {
        (response.content as Oficina[]).forEach(titulo => {});
      }),
      map((response: any) => {
        (response.content as Oficina[]).map(titulo => {
          return titulo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Oficina[]).forEach(titulo => {});
      })
    );
  }

  getAllOficinasByPiso(piso: Piso): Observable<Oficina[]> {
    return this.http.get<Oficina[]>(`${this.host}/vigentes/${piso.idPiso}`);
  }

  getReporte(parametros: any): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte`, parametros, httpOptionsPDF);
  } 
}

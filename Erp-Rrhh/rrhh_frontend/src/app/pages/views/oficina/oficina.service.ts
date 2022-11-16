import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Oficina } from '../../../entities/oficina';
import { Piso } from '../../../entities/piso';
import {httpOptionsPDF} from '../../../config/constantes';
import swal from 'sweetalert2';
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

  getAllOficinaByPiso(page: number, piso: Piso): Observable<any> {
    return this.http.get(`${this.host}/${page}/${piso.idPiso}`).pipe(
      tap((response: any) => {
        (response.content as Oficina[]).forEach(oficina => {});
      }),
      map((response: any) => {
        (response.content as Oficina[]).map(oficina => {
          return oficina;
        });
        return response;
      }),
      tap(response => {
        (response.content as Oficina[]).forEach(oficina => {});
      })
    );
  };

  getAllOficinasByPiso(piso: Piso): Observable<Oficina[]> {
    return this.http.get<Oficina[]>(`${this.host}/vigentes/${piso.idPiso}`);
  }

  getReporte(idInfraestructura: number, idPiso: number, tipo : string): Observable<any> {
    return this.http.get<any>(`${this.host}/reporte/${idInfraestructura}/${idPiso}/${tipo}`, httpOptionsPDF);
  } 
}

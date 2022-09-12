import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {ReclamoPuntoSedem} from '../../../entities/ReclamoPuntoSedem';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class ReclamoSedemService {

  private host = `${environment.host}/api/reclamopuntosedem`;
  constructor(private http: HttpClient) { }

  getAllReclamosPuntoSedem(page: number, idDepartamento: number): Observable<any> {
    return this.http.get<ReclamoPuntoSedem[]>(`${this.host}/page/${page}/${idDepartamento}`).pipe(
      tap((response: any) => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      }), map((response: any) => {
        (response.content as ReclamoPuntoSedem[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }), tap(response => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      })
    );
  }

  addReclamoPuntoSedem(data: ReclamoPuntoSedem): Observable<ReclamoPuntoSedem> {
    return this.http.post<ReclamoPuntoSedem>(this.host, data).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  buscarReclamoSedem(nroDocumento: string, fechaNacimiento: string): Observable<ReclamoPuntoSedem[]> {
    return this.http.get<ReclamoPuntoSedem[]>(`${this.host}/buscar/reclamo/${nroDocumento}/${fechaNacimiento}`);
  }
}


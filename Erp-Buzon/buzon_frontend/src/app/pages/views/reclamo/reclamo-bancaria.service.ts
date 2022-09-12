import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {ReclamoBancaria} from '../../../entities/ReclamoBancaria';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import {Reclamo} from '../../../entities/Reclamo';

@Injectable({
  providedIn: 'root'
})
export class ReclamoBancariaService {

  private host = `${environment.host}/api/reclamobancaria`;
  constructor(private http: HttpClient) { }

  getAllReclamosBancaria(page: number, idDepartamento: number): Observable<any> {
    return this.http.get<ReclamoBancaria>(`${this.host}/page/${page}/${idDepartamento}`).pipe(
      tap((response: any) => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      }), map((response: any) => {
        (response.content as ReclamoBancaria[]).map(reclamo => {
          return reclamo;
        });
        return response;
      }), tap(response => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      })
    );
  }

  addReclamoBancaria(data: ReclamoBancaria): Observable<ReclamoBancaria> {
    return this.http.post<ReclamoBancaria>(this.host, data).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  buscarReclamoBancaria(nroDocumento: string, fechaNacimiento: string): Observable<ReclamoBancaria[]> {
    return this.http.get<ReclamoBancaria[]>(`${this.host}/buscar/reclamo/${nroDocumento}/${fechaNacimiento}`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { tap } from 'rxjs/internal/operators/tap';
import { catchError, map } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { Cas } from '../../../entities/cas';
import swal from 'sweetalert2';
import { FilePersonal } from '../../../entities/filepersonal';

@Injectable({
  providedIn: 'root'
})
export class CasService {

  private host = `${host_local}/api/cas`;

  constructor(private http: HttpClient) { }

  getAllCas(): Observable<Cas[]> {
    return this.http.get<Cas[]>(this.host);
  }

  createCas(cas: Cas): Observable<any> {
    return this.http.post<any>(this.host, cas).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCas(cas: Cas): Observable<any> {
    return this.http.put<any>(`${this.host}/${cas.idCas}`, cas).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCas(cas: Cas): Observable<any> {
    return this.http.delete<any>(`${this.host}/${cas.idCas}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllCasByCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let codigo = parametrosBusqueda["codigo"];
    let idFilePersonal = parametrosBusqueda["idFilePersonal"];
    /*************************************************************/
    return this.http.get(`${this.host}/${page}/${codigo}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Cas[]).forEach(cas => {});
      }),
      map((response: any) => {
        (response.content as Cas[]).map(cas => {
          return cas;
        });
        return response;
      }),
      tap(response => {
        (response.content as Cas[]).forEach(cas => {});
      })
    );
  }

  getCasVigente(filePersonal: FilePersonal): Observable<Cas> {
    return this.http.get<Cas>(`${this.host}/vigente/${filePersonal.idFilePersonal}`);
  }
}

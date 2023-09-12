import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { ActivacionSubsidio } from '../../../../entities/suppv/ActivacionSubsidio';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { PackageToActivate } from '../../../../entities/suppv/Dto/PackageToActivate';

@Injectable({
  providedIn: 'root'
})
export class ActivacionSubsidioService {

  private host = `${environment.host}/api/activacionSubsidio`;

  constructor(private http: HttpClient) { }

  getFindActivaciones(page: number, idGestion: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${idGestion}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as ActivacionSubsidio[]).forEach(activacionSubsidio => {});
      }),
      map((response: any) => {
        (response.content as ActivacionSubsidio[]).map(ActivacionSubsidio => {
          return ActivacionSubsidio;
        });
        return response;
      }),
      tap(response => {
        (response.content as ActivacionSubsidio[]).forEach(ActivacionSubsidio => {});
      })
    );
  }

  createActivacionSubsidio(activacionSubsidio: ActivacionSubsidio): Observable<any> {
    return this.http.post<any>(this.host, activacionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateActivacionSubsidio(activacionSubsidio: ActivacionSubsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/${activacionSubsidio.idActivacionSubsidio}`, activacionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  cancelActivacionSubsidio(activacionSubsidio: ActivacionSubsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/cancel/${activacionSubsidio.idActivacionSubsidio}`, activacionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getActivacionEnProceso(): Observable<ActivacionSubsidio> {
    return this.http.get<ActivacionSubsidio>(`${this.host}/enProceso`);
  }

  getGenerateDetail(page: number, idActivacionSubsidio:number): Observable<any> {
    return this.http.get<any>(`${this.host}/generateDetail/${page}/${idActivacionSubsidio}`);
  }
}

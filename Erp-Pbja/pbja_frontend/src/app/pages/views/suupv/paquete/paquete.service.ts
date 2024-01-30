import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { Paquete } from '../../../../entities/suppv/paquete';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PaqueteService {

  private host = `${environment.host}/api/paquete`;

  constructor(private http: HttpClient) { }

  getAllPaquete(): Observable<Paquete[]> {
    return this.http.get<Paquete[]>(this.host);
  }

  getAllPaquetes(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as Paquete[]).forEach(paquete => {});
      }),
      map((response: any) => {
        (response.content as Paquete[]).map(paquete => {
          return paquete;
        });
        return response;
      }),
      tap(response => {
        (response.content as Paquete[]).forEach(paquete => {});
      })
    );
  }

  createPaquete(paquete: Paquete): Observable<any> {
    return this.http.post<any>(this.host, paquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePaquete(paquete: Paquete): Observable<any> {
    return this.http.put<any>(`${this.host}/${paquete.idPaquete}`, paquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deletePaquete(paquete: Paquete): Observable<any> {
    return this.http.delete<any>(`${this.host}/${paquete.idPaquete}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getPaquete(idpaquete: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idpaquete}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

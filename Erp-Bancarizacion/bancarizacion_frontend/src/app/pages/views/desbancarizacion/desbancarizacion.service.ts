import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { DataDesbancarizacionDto } from '../../../DTO/DataDesbancarizacionDto';
import { DataDesbancarizadosDTO } from '../../../DTO/DataDesbancarizadosDTO';

@Injectable({
  providedIn: 'root'
})
export class DesbancarizacionService {

  private host = `${environment.host}/api`;

  constructor(private http: HttpClient) { }

  getSearchPersonaBja(busqueda: String): Observable<any> {
    console.log('Ingreso la servicio');
    return this.http.get<any>(`${this.host}/persona/bancarizacion/${busqueda}`).pipe(
      catchError((e: HttpErrorResponse) => {
        if(e.status === 404) {
          console.log('Error 404: Recurso no encontrado');
          return throwError(e.error.mensaje);
        } else if (e.status === 500) {
          console.log('Error 500: Ocurrio un error interno');
          return throwError(e.error.mensaje);
        } else {
          return throwError(e.message);
        }
      })
    );
  }

  desbancarizar(data: DataDesbancarizacionDto): Observable<any> {
    return this.http.post<any>(`${this.host}/desbancarizar`, data).pipe(
      catchError((e: HttpErrorResponse) => {
        if(e.status === 400) {
          console.log('Error 400: Error en la solicitud');
          return throwError(e.error.mensaje);
        } else {
          return throwError(e.message);
        }
      })
    );
  }

  getDesbancarizados(): Observable<DataDesbancarizadosDTO[]> {
    return this.http.get<DataDesbancarizadosDTO[]>(`${this.host}/desbancarizadas`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { PaqueteMigrado } from '../../../../entities/suppv/paqueteMigrado';

@Injectable({
    providedIn: 'root'
  })
export class PaqueteMigradoService {

    private host = `${environment.host}/api/paqueteMigrado`;

    constructor(private http: HttpClient) { }

    getAllPaqueteMigrado(): Observable<PaqueteMigrado[]> {
      return this.http.get<PaqueteMigrado[]>(this.host);
    }

    createPaqueteMigrado(paqueteMigrado: PaqueteMigrado): Observable<any> {
      return this.http.post<any>(this.host, paqueteMigrado).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    getPaqueteHabilitado(idPaqueteHabilitado: number): Observable<any> {
      return this.http.get<any>(`${this.host}/${idPaqueteHabilitado}`).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

}

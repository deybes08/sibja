import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Titular } from '../../../entities/titular';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { formatdatepicker } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class TitularSuppvService {

  private host = `${environment.host}/api/titular`;

  constructor(private http: HttpClient) { }

  formatdatepicker = formatdatepicker;

  getAllTitular(): Observable<Titular[]> {
    return this.http.get<Titular[]>(this.host);
  }

  getAllTitulares(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as Titular[]).forEach(titular => {});
      }),
      map((response: any) => {
        (response.content as Titular[]).map(titular => {
          return titular;
        });
        return response;
      }),
      tap(response => {
        (response.content as Titular[]).forEach(titular => {});
      })
    );
  }

  createTitular(titular: Titular): Observable<any> {
    return this.http.post<any>(this.host, titular).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTitular(titular: Titular): Observable<any> {
    return this.http.put<any>(`${this.host}/${titular.idTitular}`, titular).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTitular(titular: Titular): Observable<any> {
    return this.http.delete<any>(`${this.host}/${titular.idTitular}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getTitular(buscarBeneficiario: BuscarBeneficiario): Observable<any> {
    return this.http.get<any>(`${this.host}/${buscarBeneficiario.nroDocumento+buscarBeneficiario.complemento}/${formatdatepicker(buscarBeneficiario.fechaNacimiento)}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

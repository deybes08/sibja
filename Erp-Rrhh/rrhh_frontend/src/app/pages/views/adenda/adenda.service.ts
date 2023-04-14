import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Adenda } from '../../../entities/Adenda';
import swal from 'sweetalert2';
import { Contrato } from '../../../entities/contrato';

@Injectable({
  providedIn: 'root'
})
export class AdendaService {

  private host = `${environment.host}/api/adenda`;

  constructor(private http: HttpClient) { }

  getAllAdendas(): Observable<Adenda[]> {
    return this.http.get<Adenda[]>(this.host);
  }

  getAllAdendasByContrato(contrato: Contrato): Observable<Adenda[]> {
    return this.http.get<Adenda[]>(`${this.host}/byIdContrato/${contrato.idCondicionLaboral}`);
  }

  getAllAdendasActivosByContrato(contrato: Contrato): Observable<Adenda[]> {
    return this.http.get<Adenda[]>(`${this.host}/activo/${contrato.idCondicionLaboral}`);
  }

  createAdenda(adenda: Adenda): Observable<any> {
    return this.http.post<any>(this.host, adenda).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateAdenda(adenda: Adenda): Observable<any> {
    return this.http.put<any>(`${this.host}/${adenda.idAdenda}`, adenda).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  bajaAdenda(adenda: Adenda): Observable<any> {
    return this.http.put<any>(`${this.host}/recindir/${adenda.idAdenda}`, adenda).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteAdenda(adenda: Adenda): Observable<any> {
    return this.http.delete<any>(`${this.host}/${adenda.idAdenda}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

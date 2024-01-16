import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { keySedem } from './../../../../config/constantes';
import { environment } from './../../../../../environments/environment';
import { SucursalSedem } from '../../../../entities/suppv/sucursalSedemDTO';

@Injectable({
  providedIn: 'root'
})
export class SucursalSedemService {

  private host = `${environment.host}/api/sucursalSedem`;
  private hostSedem = `https://api-produccion.subsidio.gob.bo/apipedido/api/Bono/obtieneSucursalCoordenada`;

  private keySedem = keySedem;

  constructor(private http: HttpClient) { }

  getAllSucursalSedem(): Observable<SucursalSedem[]> {
    return this.http.get<SucursalSedem[]>(this.host);
  }

  createSucursalSedem(sucursalSedem: SucursalSedem): Observable<any> {
    return this.http.post<any>(this.host, sucursalSedem).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        //swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateSucursalSedem(sucursalSedem: SucursalSedem): Observable<any> {
    return this.http.put<any>(`${this.host}/${sucursalSedem.idSucursalSedem}`, sucursalSedem).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteSucursalSedem(sucursalSedem: SucursalSedem): Observable<any> {
    return this.http.delete<any>(`${this.host}/${sucursalSedem.idSucursalSedem}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getConsultaSucursalSedem(): Observable<any> {
    return this.http.get<any>(`${this.hostSedem}`, {headers: {passport: this.keySedem}});
  }

  getSucursalSedemPorCodigoPuntoDistribucion(codigo: string): Observable<any> {
    return this.http.get<any>(`${this.host}/codigoPuntoDistribucion/${codigo}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        return throwError(e);
      })
    );
  }

}

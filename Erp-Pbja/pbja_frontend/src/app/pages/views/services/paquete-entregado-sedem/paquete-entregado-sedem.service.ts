import  swal from 'sweetalert2';
import { PaqueteEntregadoSedem } from '../../../../entities/suppv/paqueteEntregadoSedemDTO';
import { keySedem } from './../../../../config/constantes';
import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class PaqueteEntregadoSedemService {

  private host = `${environment.host}/api/paqueteEntregadoSedem`;
  private hostSedem = `https://api-produccion.subsidio.gob.bo/apipedido/api/Bono/obtieneEntregaPaquete`;

  private keySedem = keySedem;

  constructor(private http: HttpClient) { }

  getAllPaqueteEntregadoSedem(): Observable<PaqueteEntregadoSedem[]> {
    return this.http.get<PaqueteEntregadoSedem[]>(this.host);
  }

  createPaqueteEntregadoSedem(paqueteEntregadoSedem: PaqueteEntregadoSedem): Observable<any> {
    return this.http.post<any>(this.host, paqueteEntregadoSedem).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        //swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePaqueteEntregadoSedem(paqueteEntregadoSedem: PaqueteEntregadoSedem): Observable<any> {
    return this.http.put<any>(`${this.host}/${paqueteEntregadoSedem.idPaqueteEntregadoSedem}`, paqueteEntregadoSedem).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deletePaqueteEntregadoSedem(paqueteEntregadoSedem: PaqueteEntregadoSedem): Observable<any> {
    return this.http.delete<any>(`${this.host}/${paqueteEntregadoSedem.idPaqueteEntregadoSedem}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getPaqueteEntregadoSedemPorNroDistribucion(idNroDistribucion: number): Observable<any> {
    return this.http.get<any>(`${this.host}/nroDistribucion/${idNroDistribucion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  getConsultaPaqueteEntregadoSedem(documento: String): Observable<any> {
    return this.http.get<any>(`${this.hostSedem}?pCI=${documento}`, {headers: {passport: this.keySedem}});
  }

}

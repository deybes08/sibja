import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { TipoBoleta } from '../../../entities/TipoBoleta';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TipoBoletasService {
private host = `${environment.host_appReloj}/api/tipoBoleta`;

  constructor(private http: HttpClient) { }

  getAllTipoBoleta(): Observable<TipoBoleta[]> {
    return this.http.get<TipoBoleta[]>(this.host);
  }

  getAllTipoBoletaActivos(): Observable<TipoBoleta[]> {
    return this.http.get<TipoBoleta[]>(`${this.host}/activos`);
  }

  createTipoBoleta(tipoBoleta: TipoBoleta): Observable<any> {
    return this.http.post<any>(this.host, tipoBoleta).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoBoleta(tipoBoleta: TipoBoleta): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoBoleta.idTipoBoleta}`, tipoBoleta).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  bajaBoleta(tipoBoleta: TipoBoleta): Observable<any> {
    return this.http.put<any>(`${this.host}/baja/${tipoBoleta.idTipoBoleta}`, tipoBoleta).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  altaBoleta(tipoBoleta: TipoBoleta): Observable<any> {
    return this.http.put<any>(`${this.host}/alta/${tipoBoleta.idTipoBoleta}`, tipoBoleta).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoBoleta(tipoBoleta: TipoBoleta): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoBoleta.idTipoBoleta}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

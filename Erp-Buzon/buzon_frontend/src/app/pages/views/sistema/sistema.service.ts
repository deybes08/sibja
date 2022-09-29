import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {Sistema} from '../../../entities/sistema';
import {environment} from '../../../../environments/environment';
import {catchError} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class SistemaService {

  private host = `${environment.host_registrarSistema}/api/sistema`;

  constructor(private http: HttpClient) {
  }

  getAllSistema(): Observable<Sistema[]> {
    return this.http.get<Sistema[]>(`${this.host}`);
  }

  getAllSistemaActivos(): Observable<Sistema[]> {
    return this.http.get<Sistema[]>(`${this.host}/activo`);
  }

  getAllSistemaByUsuario(idusuario: number): Observable<Sistema[]> {
    return this.http.get<Sistema[]>(`${this.host}/usuario/${idusuario}`);
  }

  getSistema(idsistema: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idsistema}`);
  }

  createSistema(sistema: Sistema): Observable<any> {
    return this.http.post<any>(this.host, sistema).pipe(
      catchError(e => {
        if (e.status == 400) {
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateSistema(sistema: Sistema): Observable<any> {
    return this.http.put<any>(`${this.host}/${sistema.idsistema}`, sistema).pipe(
      catchError(e => {
        if (e.status == 400) {
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deleteSistema(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

}

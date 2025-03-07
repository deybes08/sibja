import { Injectable } from '@angular/core';
import { Justificativo } from '../../../entities/Justificativo';
import { Observable, throwError } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../../environments/environment';
import { catchError } from 'rxjs/operators';

import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class JustificativoService {

  private host = `${environment.host_appReloj}/api/justificativo`;

  constructor(private http: HttpClient) { }
  
    getAllTipoBoleta(): Observable<Justificativo[]> {
      return this.http.get<Justificativo[]>(this.host);
    }
  
    createJustificativo(justificativo: Justificativo): Observable<any> {
      return this.http.post<any>(this.host, justificativo).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createJustificativoSP(justificativo: Justificativo): Observable<any> {
      return this.http.post<any>(`${this.host}/sp`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createJustificativoScP(justificativo: Justificativo): Observable<any> {
      return this.http.post<any>(`${this.host}/scp`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createJustificativoCB(justificativo: Justificativo): Observable<any> {
      return this.http.post<any>(`${this.host}/cb`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    createJustificativoTO(justificativo: Justificativo): Observable<any> {
      return this.http.post<any>(`${this.host}/to`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.error);
          swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    getAllJustificativosSolicitados(id: number): Observable<Justificativo[]> {
      return this.http.get<Justificativo[]>(`${this.host}/solicitados/${id}`);
    }

    getAllJustificativosSolicitadosSP(id: number): Observable<Justificativo[]> {
      return this.http.get<Justificativo[]>(`${this.host}/solicitados/sp/${id}`);
    }

    getAllJustificativosSolicitadosScP(id: number): Observable<Justificativo[]> {
      return this.http.get<Justificativo[]>(`${this.host}/solicitados/scp/${id}`);
    }

    getAllJustificativosSolicitadosCB(id: number): Observable<Justificativo[]> {
      return this.http.get<Justificativo[]>(`${this.host}/solicitados/cb/${id}`);
    }

    getAllJustificativosSolicitadosTO(id: number): Observable<Justificativo[]> {
      return this.http.get<Justificativo[]>(`${this.host}/solicitados/to/${id}`);
    }

    aprobarJustificativo(justificativo: Justificativo): Observable<any> {
      return this.http.put<any>(`${this.host}/aprobar/${justificativo.idJustificativo}`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Editar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    aprobarJustificativoSP(justificativo: Justificativo): Observable<any> {
      return this.http.put<any>(`${this.host}/aprobar/sp/${justificativo.idJustificativo}`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Editar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    aprobarJustificativoScP(justificativo: Justificativo): Observable<any> {
      return this.http.put<any>(`${this.host}/aprobar/scp/${justificativo.idJustificativo}`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Editar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    aprobarJustificativoCB(justificativo: Justificativo): Observable<any> {
      return this.http.put<any>(`${this.host}/aprobar/cb/${justificativo.idJustificativo}`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Editar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

    aprobarJustificativoTO(justificativo: Justificativo): Observable<any> {
      return this.http.put<any>(`${this.host}/aprobar/to/${justificativo.idJustificativo}`, justificativo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Error al Editar', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
}

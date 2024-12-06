import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { AsignacionHora } from '../../../entities/AsignacionHora';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class AsignacionHorasService {

  private host = `${environment.host_appReloj}/api/asignacionHora`;

  constructor(private http: HttpClient) { }

  getAllDetalleHora(): Observable<AsignacionHora[]> {
    return this.http.get<AsignacionHora[]>(this.host);
  }

  getAllAsignacionHoraByBiometrico(id: number): Observable<AsignacionHora[]> {
    return this.http.get<AsignacionHora[]>(`${this.host}/vigentes/biometrico/${id}`);
  }

  createAsignacionHoraNacionalLaPaz(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.post<any>(this.host, asignacionHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createAsignacionHoraSucrePotosi(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.post<any>(`${this.host}/sucrePotosi`, asignacionHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createAsignacionHoraSantaCruzPando(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.post<any>(`${this.host}/santaCruzPando`, asignacionHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createAsignacionHoraCochabambaBeni(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.post<any>(`${this.host}/cochabambaBeni`, asignacionHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createAsignacionHoraTarijaOruro(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.post<any>(`${this.host}/tarijaOruro`, asignacionHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionHoraNacionalLaPaz(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.put<any>(`${this.host}/${asignacionHora.idAsignacionHora}`, asignacionHora).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteDetalleHora(asignacionHora: AsignacionHora): Observable<any> {
    return this.http.delete<any>(`${this.host}/${asignacionHora.idAsignacionHora}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

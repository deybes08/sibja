
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from './../../../../../environments/environment';
import { AsignacionTitularSuppv } from '../../../../entities/suppv/asignacionTitularSuppv';
import { AsignacionTitularSuppvDTO } from '../../../../entities/suppv/asignacionTitularSuppvDTO';
import { Persona } from '../../../../entities/persona';

@Injectable({
  providedIn: 'root'
})
export class AsignacionTitularSuppvService {

  private host = `${environment.host}/api/asignacionTitularSuppv`;

  constructor(private http: HttpClient) { }

  getAllAsignacionTitularSuppv(): Observable<AsignacionTitularSuppv[]> {
    return this.http.get<AsignacionTitularSuppv[]>(this.host);
  }

  getAsignacionTitularSuppv(asignacionTitularSuppv: AsignacionTitularSuppv): Observable<any> {
    return this.http.get<any>(`${this.host}/${asignacionTitularSuppv}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionTitularSuppv(asignacionTitularSuppv: AsignacionTitularSuppv): Observable<any> {
    return this.http.put<any>(`${this.host}/${asignacionTitularSuppv.idAsignacionTitularSuppv}`, asignacionTitularSuppv).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteAsignacionTitularSuppv(asignacionTitularSuppv: AsignacionTitularSuppv): Observable<any> {
    return this.http.delete<any>(`${this.host}/${asignacionTitularSuppv.idAsignacionTitularSuppv}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createAsignacionTitularSuppv(asignacionTitularSuppv: AsignacionTitularSuppvDTO): Observable<any> {
    return this.http.post<any>(`${this.host}`, asignacionTitularSuppv).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAsignacionTitularSuppvIdsubsidio(idsubsidio: number): Observable<any> {
    return this.http.get<any>(`${this.host}/subsidio/${idsubsidio}`);
  }

  getAsignacionTitularSuppvIdBeneficiario(idbeneficiario: number): Observable<any> {
    return this.http.get<any>(`${this.host}/beneficiario/${idbeneficiario}`);
  }

  createPersonaAutorizada(persona: Persona, id: number): Observable<any> {
    return this.http.post<any>(`${this.host}/personaAutorizada/${id}`, persona).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  listarAnterioresTitulares(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/listarAnterioresTitulares/${id}`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import {httpOptionsPDF} from '../../../../config/constantes';
import { Subsidio } from '../../../../entities/suppv/subsidio';

@Injectable({
  providedIn: 'root'
})
export class SubsidioService {

  private host = `${environment.host}/api/subsidio`;

  constructor(private http: HttpClient) { }

  getAllSubsidio(): Observable<Subsidio[]> {
    return this.http.get<Subsidio[]>(this.host);
  }

  getSubsidio(idSubsidio: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createSubsidio(subsidio: Subsidio): Observable<any> {
    return this.http.post<any>(this.host, subsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateSubsidio(subsidio: Subsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/${subsidio.idSubsidio}`, subsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteSubsidio(subsidio: Subsidio): Observable<any> {
    return this.http.delete<any>(`${this.host}/${subsidio.idSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  finalizarSubsidio(subsidio: Subsidio, estado:string): Observable<any> {
    return this.http.put<any>(`${this.host}/cambiaEstado/${subsidio.idSubsidio}/${estado}`, subsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getReporteSubsidio(idPersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/reporte/${idPersona}`, httpOptionsPDF);
  }

  verificarSubsidio(idPersona: number): Observable<Subsidio[]> {
    return this.http.get<Subsidio[]>(`${this.host}/verificarSubsidios/${idPersona}`);
  }

  subsidiosAsignados(idPersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/subsidiosAsignados/${idPersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  anularSubsidio(subsidio: Subsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/anular/${subsidio.idSubsidio}`, subsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );  
  }

  suspenderSubsidio(subsidio: Subsidio, id:number): Observable<any> {
    return this.http.put<any>(`${this.host}/suspenderSubsidio/${subsidio.idSubsidio}/${id}`, subsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  finalizarPrimeraHabilitacion(subsidio: Subsidio, id:number): Observable<any> {
    return this.http.put<any>(`${this.host}/finalizarPrimeraHabilitacion/${id}`, subsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  verificarSubsidioProcesado(idSubsidio: number): Observable<Subsidio[]> {
    return this.http.get<Subsidio[]>(`${this.host}/verificarSubsidioProcesado/${idSubsidio}`);
  }

}
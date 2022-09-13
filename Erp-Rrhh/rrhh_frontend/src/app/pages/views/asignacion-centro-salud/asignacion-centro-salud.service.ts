import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import { Medico } from '../../../entities/Medico';
import { catchError, map, tap } from 'rxjs/operators';
import { throwError } from 'rxjs';
import swal from 'sweetalert2';


@Injectable({
  providedIn: 'root'
})
export class AsignacionCentroSaludService {

  private host = `${environment.host}/api/asignacionCentroSalud`;

  constructor(private http: HttpClient) { }

  getAllAsignacionCentroSaludByNroDocumentoAsignacion(page: number, medico: Medico, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/${page}/${medico.idpersona}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as AsignacionCentroSalud[]).forEach(asignacionCentroSalud => {});
      }),
      map((response: any) => {
        (response.content as AsignacionCentroSalud[]).map(asignacionCentroSalud => {
          return asignacionCentroSalud;
        });
        return response;
      }),
      tap(response => {
        (response.content as AsignacionCentroSalud[]).forEach(asignacionCentroSalud => {});
      })
    );
  }

  createAsignacion(asignacionCentroSalud: AsignacionCentroSalud): Observable<any> {
    return this.http.post<any>(this.host, asignacionCentroSalud).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateAsignacion(asignacionCentroSalu: AsignacionCentroSalud): Observable<any> {
    return this.http.put<any>(`${this.host}/${asignacionCentroSalu.idAsignacionCentroSalud}`, asignacionCentroSalu).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAsignacionCentroSaludActiva(medico: Medico): Observable<any> {
    return this.http.get<any>(`${this.host}/activo/${medico.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

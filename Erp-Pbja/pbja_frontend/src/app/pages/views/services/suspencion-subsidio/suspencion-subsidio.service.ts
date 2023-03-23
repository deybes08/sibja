import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { SuspencionSubsidio } from '../../../../entities/suppv/suspencionSubsidio';
import { formatdatepicker } from './../../../../config/constantes';
import { environment } from './../../../../../environments/environment';
import { Subsidio } from '../../../../entities/suppv/subsidio';

@Injectable({
  providedIn: 'root'
})
export class SuspencionSubsidioService {

  private host = `${environment.host}/api/suspencionSubsidio`;

  constructor(private http: HttpClient) { }

  formatdatepicker = formatdatepicker;

  getAllSuspencionSubsidio(): Observable<SuspencionSubsidio[]> {
    return this.http.get<SuspencionSubsidio[]>(this.host);
  }

  createSuspencionSubsidio(suspencionSubsidio: SuspencionSubsidio): Observable<any> {
    return this.http.post<any>(this.host, suspencionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateSuspencionSubsidio(suspencionSubsidio: SuspencionSubsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/${suspencionSubsidio.idSuspencionSubsidio}`, suspencionSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteSuspencionSubsidio(suspencionSubsidio: SuspencionSubsidio): Observable<any> {
    return this.http.delete<any>(`${this.host}/${suspencionSubsidio.idSuspencionSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getSuspencionSubsidio(suspencionSubsidio: SuspencionSubsidio): Observable<any> {
    return this.http.get<any>(`${this.host}/${suspencionSubsidio.idSuspencionSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getSuspencionSubsidioPorSubsidio(subsidio: Subsidio): Observable<any> {
    return this.http.get<any>(`${this.host}/subsidio/${subsidio.idSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

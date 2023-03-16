import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { TipoBeneficiario } from '../../../entities/TipoBeneficiario';
import swal from 'sweetalert2';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';

@Injectable({
  providedIn: 'root'
})
export class TipoBeneficiarioService {

  private host = `${environment.host}/api/tipoBeneficiario`;

  constructor(private http: HttpClient) { }

  getAllTipoBeneficiario(): Observable<TipoBeneficiario[]> {
    return this.http.get<TipoBeneficiario[]>(this.host);
  }

  getTipoBeneficiario(buscar: string, page: number): Observable<any> {

    return this.http.get<any>(`${this.host}/page/${page}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as PersonaBJA[]).forEach(personaBja => {});
      }),
      map((response: any) => {
        (response.content as PersonaBJA[]).map(personaBja => {
          return personaBja;
        });
        return response;
      }),
      tap(response => {
        (response.content as PersonaBJA[]).forEach(personaBja => {});
      })
    );
  }

  createTipoBeneficiario(TipoBeneficiario: TipoBeneficiario): Observable<any> {
    return this.http.post<any>(this.host, TipoBeneficiario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoBeneficiario(tipoBeneficiario: TipoBeneficiario): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoBeneficiario.idParametrica}`, tipoBeneficiario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoEmbarazo(tipoBeneficiario: TipoBeneficiario): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoBeneficiario.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

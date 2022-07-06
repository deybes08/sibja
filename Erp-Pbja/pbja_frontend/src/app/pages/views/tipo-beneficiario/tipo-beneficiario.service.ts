import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { TipoBeneficiario } from '../../../entities/TipoBeneficiario';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TipoBeneficiarioService {

  private host = `${environment.host}/api/tipoBeneficiario`;

  constructor(private http: HttpClient) { }

  getAllTipoBeneficiario(): Observable<TipoBeneficiario[]> {
    return this.http.get<TipoBeneficiario[]>(this.host);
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

  deleteCausa(tipoBeneficiario: TipoBeneficiario): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoBeneficiario.idParametrica}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

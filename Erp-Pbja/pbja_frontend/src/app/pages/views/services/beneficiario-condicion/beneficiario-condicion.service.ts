import { BeneficiarioCondicion } from './../../../../entities/bja/beneficiarioCondicion';
import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class BeneficiarioCondicionService {

  private host = `${environment.host}/api/beneficiarioCondicion`;

  constructor(private http: HttpClient) { }

  getAllBeneficiarioCondicion(): Observable<BeneficiarioCondicion[]> {
    return this.http.get<BeneficiarioCondicion[]>(this.host);
  }

  getBeneficiarioCondicion(idpersona: number, tipo: string): Observable<any> {
    return this.http.get<any>(`${this.host}/beneficiario/${idpersona}/${tipo}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createBeneficiarioCondicion(beneficiarioCondicion: BeneficiarioCondicion): Observable<any> {
    return this.http.post<any>(this.host, beneficiarioCondicion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateBeneficiarioCondicion(beneficiarioCondicion: BeneficiarioCondicion): Observable<any> {
    return this.http.put<any>(`${this.host}/${beneficiarioCondicion.idBeneficiarioCondicion}`, beneficiarioCondicion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteBeneficiarioCondicion(beneficiarioCondicion: BeneficiarioCondicion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${beneficiarioCondicion.idBeneficiarioCondicion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { formatdatepicker } from '../../../../config/constantes';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Persona } from '../../../../entities/persona';
@Injectable({
  providedIn: 'root'
})
export class BeneficiarioService {

  private host = `${environment.host}/api/beneficiario`;
  private host2 = `${environment.host}/api`;

  formatdatepicker = formatdatepicker;

  constructor(private http: HttpClient) { }

  getAllBeneficiario(): Observable<Beneficiario[]> {
    return this.http.get<Beneficiario[]>(this.host);
  }

  getBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.get<any>(`${this.host}/${beneficiario}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getBeneficiarioId(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.put<any>(`${this.host}/${beneficiario.idpersona}`, beneficiario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.delete<any>(`${this.host}/${beneficiario.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.post<any>(`${this.host}`, beneficiario).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getBeneficiarioPostgres(buscarBeneficiario: any): Observable<any> {
    return this.http.get<any>(`${this.host}/${buscarBeneficiario.nroDocumento+buscarBeneficiario.complemento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getGestanteSqlServer(buscarBeneficiario: any): Observable<any> {

    var documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != '') {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.host2}/gestanteSuppv/buscarDos/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getGestanteV3(buscarBeneficiario: any): Observable<any> {

    var documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != undefined) {
      //documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
      documento = buscarBeneficiario.nroDocumento + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.host2}/gestanteSuppv/buscarTres/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  findBeneficiarioDisponible(nroDocumento: string): Observable<Persona[]> {
    return this.http.get<Persona[]>(`${this.host}/obtenerBeneficiariosDisponibles/${nroDocumento}`);
  }
  
}

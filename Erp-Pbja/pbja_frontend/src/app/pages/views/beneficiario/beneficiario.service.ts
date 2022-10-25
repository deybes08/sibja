import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Beneficiario } from '../../../entities/beneficiario';
import swal from 'sweetalert2';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { formatdatepicker } from '../../../config/constantes';
import { SucursalSedem } from '../../../entities/SucursalSedem';
import { keySedem } from '../../../config/constantes';
import { PruebaSedem } from '../../../entitiesSecondary/pruebaSedem';
@Injectable({
  providedIn: 'root'
})
export class BeneficiarioService {

  private hostSedem = `https://api-pruebas.sedem.gob.bo/apipedido//api/Bono/obtieneEntregaPaquete?pCI`;
  
  private host = `${environment.host}/api/beneficiario`;
  private host2 = `${environment.host}/api`;
  private keySedem = keySedem;

  formatdatepicker = formatdatepicker;

  constructor(private http: HttpClient) { }

  getAllSucursalSedem(documento: string): Observable<any> {
    return this.http.get<any>(`${this.hostSedem}=${documento}`, {headers: {passport: this.keySedem}});
  }

  getAllBeneficiario(): Observable<Beneficiario[]> {7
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
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getBeneficiarioPostgres(buscarBeneficiario: BuscarBeneficiario): Observable<any> {
    return this.http.get<any>(`${this.host}/${buscarBeneficiario.nroDocumento+buscarBeneficiario.complemento}/${formatdatepicker(buscarBeneficiario.fechaNacimiento)}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getGestanteSqlServer(buscarBeneficiario: BuscarBeneficiario): Observable<any> {

    var documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != '') {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.host2}/gestanteSuppv/buscarDos/${documento}/${formatdatepicker(buscarBeneficiario.fechaNacimiento)}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Beneficiario } from '../../../entities/beneficiario';
import swal from 'sweetalert2';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { formatdatepicker } from '../../../config/constantes';
@Injectable({
  providedIn: 'root'
})
export class BeneficiarioService {

  private host = `${environment.host}/api`;

  formatdatepicker = formatdatepicker;

  constructor(private http: HttpClient) { }

  createBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.post<any>(`${this.host}/beneficiario`, beneficiario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getBeneficiarioPostgres(buscarBeneficiario: BuscarBeneficiario): Observable<any> {
    return this.http.get<any>(`${this.host}/beneficiario/${buscarBeneficiario.nroDocumento+buscarBeneficiario.complemento}/${formatdatepicker(buscarBeneficiario.fechaNacimiento)}`).pipe(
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

    return this.http.get<any>(`${this.host}/gestanteSuppv/buscarDos/${documento}/${formatdatepicker(buscarBeneficiario.fechaNacimiento)}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }


  getCalculaRangoFechasHabilitacion(fum: Date): Observable<any> {
    return this.http.get<any>(`${this.host}/beneficiario/calculaRango/${fum}`);
  }
}

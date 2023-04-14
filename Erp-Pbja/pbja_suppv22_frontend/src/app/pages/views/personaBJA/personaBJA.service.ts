import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { formatdatepicker } from '../../../config/constantes';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';

@Injectable({
    providedIn: 'root'
  })
export class PersonaBJAService {

    private host = `${environment.host}/api/personaBja`;

    constructor(private http: HttpClient) { }

    formatdatepicker = formatdatepicker;

    getBuscarPersonaBja(buscarBeneficiario: BuscarBeneficiario): Observable<PersonaBJA[]> {
      return this.http.post<PersonaBJA[]>(`${this.host}/buscar`, buscarBeneficiario);
    }

    getBuscarPersonaPorParametros(buscarBeneficiario: BuscarBeneficiario): Observable<any> {
      var documento = buscarBeneficiario.nroDocumento;
      if(buscarBeneficiario.complemento != undefined && buscarBeneficiario.complemento != '') {
        documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
      }
      return this.http.get<any>(`${this.host}/buscar/${documento}/${formatdatepicker(buscarBeneficiario.fechaNacimiento)}`).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          swal.fire('Cuidado', e.error.mensaje, 'warning');
          return throwError(e);
        })
      );
    }
}

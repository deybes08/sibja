import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { PaqueteMigrado } from '../../../../entities/suppv/paqueteMigrado';
import { PaqueteEliminado } from '../../../../entities/suppv/paqueteEliminado';

@Injectable({
    providedIn: 'root'
  })
export class PaqueteEliminadoService {

    private host = `${environment.host}/api/paqueteEliminado`;

    constructor(private http: HttpClient) { }

    getAllPaqueteEliminado(buscarBeneficiario: any): Observable<any> {

        let documento = buscarBeneficiario.nroDocumento;
        if(buscarBeneficiario.complemento != undefined && buscarBeneficiario.complemento != '' && buscarBeneficiario.complemento != null) {
          documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
        }    
        return this.http.get<any>(`${this.host}/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
          catchError(e => {
            console.log(e.error.mensaje);
            Swal.fire('Error al Crear', e.error.mensaje, 'error');
            return throwError(e);
          })
        );
      }

    createPaqueteEliminado(paqueteEliminado: PaqueteEliminado): Observable<any> {
      return this.http.post<any>(this.host, paqueteEliminado).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }

}
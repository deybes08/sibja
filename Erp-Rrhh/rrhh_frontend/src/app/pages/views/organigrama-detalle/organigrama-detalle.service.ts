import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import Swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class OrganigramaDetalleService {

  private host = `${environment.host_eo}/api/organigramaDetalle`;

  constructor(private http: HttpClient) { }

  updateOrganigramaDetalle(
    organigramaDetalle: OrganigramaDetalle
  ): Observable<any> {
    return this.http
      .put<any>(
        `${this.host}/updateComision/${organigramaDetalle.idorganigramadetalle}`,
        organigramaDetalle
      )
      .pipe(
        catchError((e) => {
          console.log(e.error.mensaje);
          Swal.fire("Error al editar ", e.error.mensaje, "error");
          return throwError(e);
        })
      );
  }
  
}

import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Organigrama } from '../../../entities/organigrama';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';

@Injectable({
  providedIn: "root",
})
export class OrganigramaDetalleService {
  private host = `${environment.host_local}/api/organigramaDetalle`;

  constructor(private http: HttpClient) {}

  getAllOrganigramaDetByOrganigrama(page: number,organigramaDet: OrganigramaDetalle): Observable<any> {
    return this.http.get(this.host + "/page/" + page + "/" + organigramaDet).pipe(
      tap((response: any) => {
        (response.content as OrganigramaDetalle[]).forEach(
          (organigramaDet) => {}
        );
      }),
      map((response: any) => {
        (response.content as OrganigramaDetalle[]).map((organigramaDet) => {
          return organigramaDet;
        });
        return response;
      }),
      tap((response) => {
        (response.content as OrganigramaDetalle[]).forEach(
          (organigramaDet) => {}
        );
      })
    );
  }

  getAllOrganigramaDetByUnidadOrg(page: number, organigrama: Organigrama, unidadOrganizacional: UnidadOrganizacional): Observable<any> {
    return this.http.get(this.host + "/unidadOrganizacional/" + page + "/" + organigrama.idorganigrama + "/" + unidadOrganizacional.iduo).pipe(
      tap((response: any) => {
        (response.content as OrganigramaDetalle[]).forEach(
          (organigramaDet) => {}
        );
      }),
      map((response: any) => {
        (response.content as OrganigramaDetalle[]).map((organigramaDet) => {
          return organigramaDet;
        });
        return response;
      }),
      tap((response) => {
        (response.content as OrganigramaDetalle[]).forEach(
          (organigramaDet) => {}
        );
      })
    );
  }

  createOrganigramaDetalle(organigramaDetalle: OrganigramaDetalle): Observable<any> {
    return this.http.post<any>(this.host, organigramaDetalle).pipe(
      catchError((e) => {
        console.log(e.error.mensaje);
        Swal.fire("Error al Crear", e.error.mensaje, "error");
        return throwError(e);
      })
    );
  }

  updateOrganigramaDetalle(
    organigramaDetalle: OrganigramaDetalle
  ): Observable<any> {
    return this.http
      .put<any>(
        `${this.host}/${organigramaDetalle.idorganigramadetalle}`,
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

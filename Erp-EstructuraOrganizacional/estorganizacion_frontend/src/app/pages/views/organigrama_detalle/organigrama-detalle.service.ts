import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Organigrama } from '../../../entities/organigrama';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';
import {ParametrosReporteOrgGral} from '../../../parametros/ParametrosReporteOrgGral';
import {httpOptionsPDF} from '../../../config/constantes';
import { ItemMunicipio } from "../../../entities/ItemMunicipio";

@Injectable({
  providedIn: "root",
})
export class OrganigramaDetalleService {
  private host = `${environment.host_local}/api/organigramaDetalle`;
  private hostRep = `${environment.host_local}/api`;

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
        Swal.fire("Error al Crear", e.error.error, "error");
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

  getReporteOrganigramaGral(parametrosReporte: ParametrosReporteOrgGral): Observable<any> {
    return this.http.post<any>(`${this.hostRep}/organigrama/reporte-general`, parametrosReporte, httpOptionsPDF);
  }

  getReporteOrganigramaEspecifico(parametrosReporte: ParametrosReporteOrgGral): Observable<any> {
    return this.http.post<any>(`${this.hostRep}/organigrama/reporte-especifico`, parametrosReporte, httpOptionsPDF);
  }

  getReporteOrganigramaGralExcel(parametrosReporte: ParametrosReporteOrgGral): Observable<any> {
    return this.http.post<any>(`${this.hostRep}/organigrama/reportegral-excel`, parametrosReporte, httpOptionsPDF);
  }

  getReporteOrganigramaEspecificoExcel(parametrosReporte: ParametrosReporteOrgGral): Observable<any> {
    return this.http.post<any>(`${this.hostRep}/organigrama/reporte-especifico-excel`, parametrosReporte, httpOptionsPDF);
  }

  getItemMunicipioAsignadosByDetalleOrganigrama(idOrganigramaDetalle: number): Observable<ItemMunicipio[]> {
    return this.http.get<ItemMunicipio[]>(`${this.host}/itemMunicipioAsignados/${idOrganigramaDetalle}`);
  }

  createItemMunicipio(itemMunicipio: ItemMunicipio): Observable<any> {
    return this.http.post<any>(`${this.host}/itemMunicipio`, itemMunicipio).pipe(
      catchError((e) => {
        console.log(e.error.mensaje);
        Swal.fire("Error al Crear", e.error.error, "error");
        return throwError(e);
      })
    );
  }

  deleteItemMunicipio(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/itemMunicipio/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

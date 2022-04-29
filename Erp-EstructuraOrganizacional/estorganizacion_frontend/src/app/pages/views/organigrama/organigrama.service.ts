import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable, throwError } from "rxjs";
import { catchError, map, tap } from "rxjs/operators";
import Swal from "sweetalert2";
import { environment } from '../../../../environments/environment';
import { Organigrama } from "../../../entities/organigrama";

@Injectable({
  providedIn: "root",
})
export class OrganigramaService {
  private host = `${environment.host_local}/api/organigrama`;

  constructor(private http: HttpClient) {}

  getAllOrganigrama(): Observable<Organigrama[]> {
    return this.http.get<Organigrama[]>(this.host);
  }

  getOrganigramaById(idorganigrama: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idorganigrama}`);
  }

  getOrganigramaClonar(idorganigrama: number): Observable<any> {
    return this.http.get<any>(`${this.host}/clonar/${idorganigrama}`);
  }

  getAllOrganigramaBuscador(
    page: number,
    parametrosBusqueda: object
  ): Observable<any> {
    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    /*************************************************************/
    return this.http.get(`${this.host}/buscador/${page}/${descripcion}`).pipe(
      tap((response: any) => {
        (response.content as Organigrama[]).forEach((organigrama) => {});
      }),
      map((response: any) => {
        (response.content as Organigrama[]).map((organigrama) => {
          return organigrama;
        });
        return response;
      }),
      tap((response) => {
        (response.content as Organigrama[]).forEach((organigrama) => {});
      })
    );
  }

  createOrganigrama(organigrama: Organigrama): Observable<any> {
    console.log(organigrama);
    return this.http.post<any>(this.host, organigrama).pipe(
      catchError((e) => {
        console.log(e.error.mensaje);
        Swal.fire("Error al Crear", e.error.error, "error");
        return throwError(e);
      })
    );
  }

  updateOrganigrama(organigrama: Organigrama): Observable<any> {
    return this.http
      .put<any>(`${this.host}/${organigrama.idorganigrama}`, organigrama)
      .pipe(
        catchError((e) => {
          console.log(e.error.mensaje);
          Swal.fire("Error al editar ", e.error.error, "error");
          return throwError(e);
        })
      );
  }
}

import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { throwError } from "rxjs";
import { Observable } from "rxjs-compat";
import { catchError } from "rxjs/operators";
import { environment } from "../../../../environments/environment";
import { ItemMunicipio } from "../../../entities/ItemMunicipio";
import swal from "sweetalert2";
import { AsignacionMunicipio } from "../../../entities/AsignacionMunicipio";

@Injectable({
  providedIn: "root",
})
export class ItemMunicipioService {
  private host = `${environment.host_eo}/api/itemMunicipio`;

  constructor(private http: HttpClient) {}

  updateItemMunicipio(itemMunicipio: ItemMunicipio): Observable<any> {
    return this.http
      .put<any>(`${this.host}/${itemMunicipio.idItemMunicipio}`, itemMunicipio)
      .pipe(
        catchError((e) => {
          console.log(e.error.mensaje);
          swal.fire("Error al Editar", e.error.mensaje, "error");
          return throwError(e);
        })
      );
  }

  gitItemMunicipioByMemorandum(
    idMemorandum: number
  ): Observable<ItemMunicipio> {
    return this.http
      .get<ItemMunicipio>(`${this.host}/memorandum/${idMemorandum}`)
      .pipe(
        catchError((e) => {
          console.log(e.error.mensaje);
          swal.fire("Error al Editar", e.error.mensaje, "error");
          return throwError(e);
        })
      );
  }

  updateItemMunicipioBaja(
    idMemorandum: number,
    idMunicipio: number
  ): Observable<any> {
    return this.http
      .put<any>(
        `${this.host}/baja/${idMemorandum}/${idMunicipio}`,
        idMemorandum
      )
      .pipe(
        catchError((e) => {
          console.log(e.error.mensaje);
          swal.fire("Error al Editar", e.error.mensaje, "error");
          return throwError(e);
        })
      );
  }

  updateItemMunicipioAlta(
    idMemorandum: number,
    idMunicipio: number
  ): Observable<any> {
    return this.http
      .put<any>(
        `${this.host}/alta/${idMemorandum}/${idMunicipio}`,
        idMemorandum
      )
      .pipe(
        catchError((e) => {
          console.log(e.error.mensaje);
          swal.fire("Error al Editar", e.error.mensaje, "error");
          return throwError(e);
        })
      );
  }
}

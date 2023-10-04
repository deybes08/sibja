import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable, throwError } from "rxjs";
import { catchError } from "rxjs/operators";
import swal from "sweetalert2";
import { environment } from "./../../../../../environments/environment";
import { PaqueteHabilitadoDTO } from "../../../../entities/suppv/paqueteHabilitadoDTO";

@Injectable({
  providedIn: "root",
})
export class FirmaDigitalService {
  private host = `${environment.host}/api/firmaDigital`;
  private hostJacobitus = `${environment.hostJacobitus}`;

  constructor(private http: HttpClient) {}

  verificarStatus(): Observable<any> {
    return this.http.get<any>(`${this.hostJacobitus}/status`).pipe(
      catchError((e) => {
        swal.fire("Atención", "El servicio de firma digital no está disponible. <br> Debe instalar y ejecutar el software Jacobitus", "error");
        return throwError(e);
      })
    );
  }

  verificarSmartCardConectado(): Observable<any> {
    return this.http.get<any>(`${this.hostJacobitus}/token/status`).pipe(
      catchError((e) => {
        swal.fire("Atención", "TOKEN - El servicio de firma digital no está disponible. <br> Debe instalar y ejecutar el software Jacobitus", "error");
        return throwError(e);
      })
    );
  }

  firmar(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.post<any>(`${this.host}`, paqueteHabilitado).pipe(
      catchError((e) => {
        console.log(e.error.mensaje);
        swal.fire("Error al Crear", e.error.mensaje, "error");
        return throwError(e);
      })
    );
  }

  obtenerPdfFirmado(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/obtenerPDF/${id}`);
  }
}

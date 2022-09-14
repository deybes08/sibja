import {HttpClient} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import Swal from 'sweetalert2';
import {environment} from '../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PersonaBJAService {

  //private host = `${environment.host_gerencial}/api/persona`;
  private host = `${environment.host_bancarizacion}/api/persona`;

  constructor(private http: HttpClient) {
  }

  getPersonasSinAbonoCuentaDepartamento(page: number, buscar: string, estado: string, departamento: string): Observable<any> {
    return this.http.get<any>(`${this.host}/PersonasSinAbonoCuentaDepartamento/${page}/${buscar}/${estado}/${departamento}`);
  }

  getPersonasSinAbonoCuentaEstado(page: number, buscar: string, estado: string): Observable<any> {
    return this.http.get<any>(`${this.host}/PersonasSinAbonoCuentaEstado/${page}/${buscar}/${estado}`);
  }

  getPersonasObservaciones(carnet: string, codigoUnico: number): Observable<any> {
    return this.http.get<any>(`${this.host}/PersonasObservaciones/${carnet}/${codigoUnico}`);
  }

  getPersonaBja(busqueda: string): Observable<any> {
    return this.http.get<any>(`${this.host}/${busqueda}`).pipe(
      catchError((e) => {
        console.error(e.error.mensaje);
        Swal.fire('Error', `${e.error.mensaje} `, 'warning');
        return throwError(e);
      })
    );
  }

  getAllPersonasBja(page: number, buscar: string): Observable<any> {
    return this.http.get<any>(`${this.host}/PersonasBja/${page}/${buscar}`);
  }
}

import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { PersonaBjaDto } from '../../../entities/Dto/PersonaBjaDto';
import { SintesisTitularesModificadosDTO } from '../../../entities/Dto/SintesisTitularesModificadosDTO';

@Injectable({
  providedIn: 'root'
})
export class SintesisService {

  private host = `${environment.host}/api`;

  constructor(private http: HttpClient) { }

  getSintesisModificados(): Observable<SintesisTitularesModificadosDTO[]> {
    return this.http.get<SintesisTitularesModificadosDTO[]>(`${this.host}/modificadosSintesis`);
  }

  getSearchPersonaBja(busqueda: String): Observable<any> {
    return this.http.get<any>(`${this.host}/persona/busqueda/${busqueda}`).pipe(
      catchError((e: HttpErrorResponse) => {
        if(e.status === 404) {
          console.log('Error 404: Recurso no encontrado');
          return throwError(e.error.mensaje);
        } else {
          return throwError(e.message);
        }
      })
    );
  }

  updateBeneficiario(persona: PersonaBjaDto): Observable<any> {
    return this.http.put<any>(`${this.host}/beneficiario/updateBja/${persona.documentoIdentidad}`, persona).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Editar', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  exportTxt() {
    return this.http.get(`${this.host}/export-txt`, { responseType: 'text' });
  }
}

import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { SintesisTitularesModificadosDTO } from '../../../../entities/Dto/SintesisTitularesModificadosDTO';
import { PersonaBjaDto } from '../../../../entities/Dto/PersonaBjaDto';
import { environment } from '../../../../../environments/environment';
import { PersonaTitularDto } from '../../../../entities/Dto/PersonaTitularDto';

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

  getSearchPersonaTitularBja(busqueda: String): Observable<any> {
    return this.http.get<any>(`${this.host}/persona/busquedaBja/${busqueda}`).pipe(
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
      catchError((e: HttpErrorResponse) => {
        if(e.status === 400) {
          console.log('Error 400: petición incorrecta');
          return throwError(e.error.mensaje);
        } else {
          return throwError(e.message);
        }
      })
    );
  }

  exportTxt() {
    return this.http.get(`${this.host}/export-txt`, { responseType: 'text' });
  }

  exportTxtTitular(personaTitular: PersonaTitularDto) {
    return this.http.post(`${this.host}/export-txt/titular`, personaTitular, { responseType: 'text' });
  }
}

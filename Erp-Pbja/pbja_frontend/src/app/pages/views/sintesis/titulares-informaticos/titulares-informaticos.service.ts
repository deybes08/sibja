import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { SintesisTitularesModificadosDTO } from '../../../../entities/Dto/SintesisTitularesModificadosDTO';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { PersonaBjaDto } from '../../../../entities/Dto/PersonaBjaDto';

@Injectable({
  providedIn: 'root'
})
export class TitularesInformaticosService {

  private host = `${environment.host}/api`;

  constructor(private http: HttpClient) { }

  getSintesisModificados(): Observable<SintesisTitularesModificadosDTO[]> {
    return this.http.get<SintesisTitularesModificadosDTO[]>(`${this.host}/modificadosSintesis/usuario`);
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
}

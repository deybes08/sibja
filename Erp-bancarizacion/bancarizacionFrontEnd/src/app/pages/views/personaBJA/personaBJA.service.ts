import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { host } from '../../../config/constantes';

@Injectable({
    providedIn: 'root'
  })
export class PersonaBJAService {

    private host = `${host}/api/persona`;
  
    constructor(private http: HttpClient) { }
  
    getPersonasSinAbonoCuenta(page:number,buscar:string,estado:string,departamento:string): Observable<any> {
      return this.http.get<any>(`${this.host}/PersonasSinAbonoCuenta/${page}/${buscar}/${estado}/${departamento}`);
    }

      getPersonasObservaciones(carnet:string,codigoUnico:number): Observable<any> {
      return this.http.get<any>(`${this.host}/PersonasObservaciones/${carnet}/${codigoUnico}`);
    }

}

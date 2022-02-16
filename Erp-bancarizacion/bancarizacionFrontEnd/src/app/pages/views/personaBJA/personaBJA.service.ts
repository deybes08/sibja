import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { host } from '../../../config/constantes';

@Injectable({
    providedIn: 'root'
  })
export class PersonaBJAService {

    private host = `${host}/api/persona`;
  
    constructor(private http: HttpClient) { }
  
    getPersonasSinAbonoCuenta(page:number,buscar:string): Observable<any> {
      return this.http.get<any>(`${this.host}/PersonasSinAbonoCuenta/${page}/${buscar}`);
    }

}

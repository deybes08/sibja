import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';

@Injectable({
    providedIn: 'root'
  })
export class PersonaBJAService {

    private host = `${environment.host}/api/personaBja`;
  
    constructor(private http: HttpClient) { }
  
    getBuscarPersonaPorParametros(documento: string, nacimiento: string): Observable<PersonaBJA[]> {
      return this.http.get<PersonaBJA[]>(`${this.host}/buscar/${documento}/${nacimiento}`);
    }
}

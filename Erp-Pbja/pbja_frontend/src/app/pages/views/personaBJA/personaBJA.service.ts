import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';

@Injectable({
    providedIn: 'root'
  })
export class PersonaBJAService {

    private host = `${environment.host}/api/personaBja`;
  
    constructor(private http: HttpClient) { }
  
    getBuscarPersonaBja(buscarBeneficiario: BuscarBeneficiario): Observable<PersonaBJA[]> {
      return this.http.post<PersonaBJA[]>(`${this.host}/buscar`, buscarBeneficiario);
    }
}

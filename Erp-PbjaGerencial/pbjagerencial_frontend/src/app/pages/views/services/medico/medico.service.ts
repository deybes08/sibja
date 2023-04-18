import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Medico } from '../../../../entities/medico';

@Injectable({
  providedIn: 'root'
})
export class MedicoService {

  private host = `${environment.host}/api/medico`;
  
  constructor(private http: HttpClient) { }

  getAllMedicosCentroSalud(idCentroSalud:string): Observable<Medico[]> {
    return this.http.get<Medico[]>(`${this.host}/establecimiento/${idCentroSalud}`);
  }

}

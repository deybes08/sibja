import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { CentroSalud } from '../../../../entities/centroSalud';

@Injectable({
  providedIn: 'root'
})
export class CentroSaludService {

  private host = `${environment.host}/api/centroSalud`;
  
  constructor(private http: HttpClient) { }

  getAllCentroSaluds(idmunicipio:number,idredSalud:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/${idmunicipio}/${idredSalud}`);
  }

  getAllCentroSaludsRedSalud(idredSalud:number): Observable<CentroSalud[]> {
    if(idredSalud.toString() !== 'undefined')
    return this.http.get<CentroSalud[]>(`${this.host}/redSalud/${idredSalud}`);
  }

}

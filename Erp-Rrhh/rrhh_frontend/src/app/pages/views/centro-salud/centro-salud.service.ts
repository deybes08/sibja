import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { CentroSalud } from '../../../entities/centro-salud';
import { Municipio } from '../../../entities/Municipio';

@Injectable({
  providedIn: 'root'
})
export class CentroSaludService {

  private host = `${environment.host_registrarSistema}/api/centroSalud`;

  constructor(private http: HttpClient) { }

  getCentrosSaludDisponibles(municipio: Municipio, idpersona: number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/centrosSaludDisponibleByMunicipioAsignacion/${municipio.idMunicipio}/${idpersona}`);
  }
}

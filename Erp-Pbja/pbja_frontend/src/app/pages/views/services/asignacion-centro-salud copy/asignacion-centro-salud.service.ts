import { AsignacionCentroSalud } from '../../../../entities/asignacionCentroSalud';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { CentroSalud } from '../../../../entities/centroSalud';

@Injectable({
  providedIn: 'root'
})
export class AsignacionCentroSaludService {

  private host = `${environment.host_rrhh}/api/asignacionCentroSalud`;
  private host_registrarSistema = `${environment.host_registrarSistema}/api/centroSalud`;

  constructor(private http: HttpClient) { }

  getCentrosSaludByUsuario(): Observable<AsignacionCentroSalud[]> {
    return this.http.get<AsignacionCentroSalud[]>(`${this.host}/asignadoMedico`);
  }

  getMedicoByCentrosSalud(documentoMedico: string, codigoEstablecimiento: string): Observable<AsignacionCentroSalud[]> {
    return this.http.get<AsignacionCentroSalud[]>(`${this.host}/BuscaMedicoCentrosSalud/${documentoMedico}/${codigoEstablecimiento}`);
  }

  getAllCentrosSaludByMedico(idpersona:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host_registrarSistema}/centrosSaludAsignadosMedico/${idpersona}`);
  }
//prueba
  /*getAllCentrosSaludByMedico(idpersona:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.hostprueba}/centrosSaludAsignados`);
  }*/
}

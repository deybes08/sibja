import { AsignacionCentroSalud } from '../../../../entities/asignacionCentroSalud';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { CentroSalud } from '../../../../entities/centroSalud';
import { RedSalud } from '../../../../entities/red-salud';

@Injectable({
  providedIn: 'root'
})
export class CentroSaludService {

  private host = `${environment.host_registrarSistema}/api/centroSalud`;

  constructor(private http: HttpClient) { }

  getAllCentrosSaludByMedico(idpersona:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/centrosSaludAsignadosMedico/${idpersona}`);
  }
  
  getCentrosSaludAsignadosMedico(): Observable<any> {
    return this.http.get<any>(`${this.host}/centrosAsignadosMedico`);
  }

  getCentrosSaludAll(): Observable<any> {
    return this.http.get<any>(`${this.host}`);
  }

  getAllCentrosSaludByMedicoReporte(idMunicipio: number): Observable<CentroSalud[]> {

    if(idMunicipio==0){
      return this.http.get<CentroSalud[]>(`${this.host}/todos/centrosSaludAsignadosMedico`);
    } else {
      return this.http.get<CentroSalud[]>(`${this.host}/municipio/centrosSaludAsignadosMedico/${idMunicipio}`);
    }
  }

  getAllHealthCenterAssignedDepartment(idDepartment:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/healthCenterAssignedDepartment/${idDepartment}`);
  }

  searchByDescripcion(descripcion:string): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/searchByDescripcion/${descripcion}`);
  }

  findByIdList(id:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/findById/${id}`);
  }

  getAllHealthCenterAssignedRedHealth(redSalud: RedSalud): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/healthCenterAssignedRedHealth/${redSalud.idRedSalud}`);
  }

}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { CentroSalud } from '../../../../entities/centroSalud';
import { RedSalud as RedSaludSibja} from '../../../../entities/sibja/red-salud';
import { CentroSalud as CentroSaludSibja} from './../../../../entities/sibja/centroSalud';

@Injectable({
  providedIn: 'root'
})
export class CentroSaludService {

  private host = `${environment.host}/api/centroSalud`;
  private hostCentroSaludSibja = `${environment.host_registrarSistema}/api/centroSalud`;
  
  constructor(private http: HttpClient) { }

  getAllCentroSaluds(idmunicipio:number,idredSalud:number): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/${idmunicipio}/${idredSalud}`);
  }

  getAllCentroSaludsRedSalud(idredSalud:number): Observable<CentroSalud[]> {
    if(idredSalud.toString() !== 'undefined')
    return this.http.get<CentroSalud[]>(`${this.host}/redSalud/${idredSalud}`);
  }

  getAllHealthCenterAssignedDepartment(idDepartment:number): Observable<CentroSaludSibja[]> {
    return this.http.get<CentroSaludSibja[]>(`${this.hostCentroSaludSibja}/healthCenterAssignedDepartment/${idDepartment}`);
  }

  getAllHealthCenterAssignedRedHealth(redSalud: RedSaludSibja): Observable<CentroSaludSibja[]> {
    return this.http.get<CentroSaludSibja[]>(`${this.hostCentroSaludSibja}/healthCenterAssignedRedHealth/${redSalud.idRedSalud}`);
  }

  getAllHealthCenterAssignedByCodeHealthNetwork(codeHealthNetwork: string[]): Observable<CentroSaludSibja[]> {
    return this.http.get<CentroSaludSibja[]>(`${this.hostCentroSaludSibja}/healthCenterAssignedByCodeHealthNetwork/${codeHealthNetwork}`);
  }

}

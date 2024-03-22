import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { RedSalud } from '../../../../entities/redSalud';

import { Departamento as DepartamentoSibja } from '../../../../entities/sibja/departamento';
import { RedSalud as RedSaludSibja } from './../../../../entities/sibja/red-salud';
@Injectable({
  providedIn: 'root'
})
export class RedSaludService {

private host = `${environment.host}/api/redSalud`;
private hostRedSaludSibja=`${environment.host_registrarSistema}/api/redSalud`;
  
constructor(private http: HttpClient) { }

  getAllRedSaluds(codigoDepartamento): Observable<RedSalud[]> {
      return this.http.get<RedSalud[]>(`${this.host}/${codigoDepartamento}`);
  }

  getAllHealthRedAssignedDepartamento(departamento: DepartamentoSibja): Observable<RedSaludSibja[]> {
    return this.http.get<RedSaludSibja[]>(`${this.hostRedSaludSibja}/healthRedAssignedDepartamento/${departamento.idDepartamento}`);
  }

  getAllHealthNetworkAssignedByCodeMunicipality(codeMunicipality: string[]): Observable<RedSaludSibja[]> {
    return this.http.get<RedSaludSibja[]>(`${this.hostRedSaludSibja}/healthNetworkAssignedByCodeMunicipality/${codeMunicipality}`);
  }
}

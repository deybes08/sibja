import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Departamento } from '../../../../entities/departamento';
import { RedSalud } from '../../../../entities/red-salud';

@Injectable({
  providedIn: 'root'
})
export class RedSaludService {

  private host=`${environment.host_registrarSistema}/api/redSalud`;
  
  constructor(private http: HttpClient) { }

  getAllHealthRedAssignedDepartamento(departamento: Departamento): Observable<RedSalud[]> {
    return this.http.get<RedSalud[]>(`${this.host}/healthRedAssignedDepartamento/${departamento.idDepartamento}`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Departamento } from '../../../entities/departamento';

@Injectable({
  providedIn: 'root'
})
export class DepartamentoService {

  private host=`${environment.host_registrarSistema}/api/departamento`;

  constructor(private http: HttpClient) { }

  getAllDepartamentos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(this.host);
  }

  getAllDepartamentosActivos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/activos`);
  }

  getAllDepartamentosInfraestructura(id: number): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/infraestructura/${id}`);
  }

}

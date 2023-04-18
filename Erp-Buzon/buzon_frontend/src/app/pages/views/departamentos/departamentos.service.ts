import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {Departamento} from '../../../entities/Departamento';

@Injectable({
  providedIn: 'root'
})
export class DepartamentosService {

  private host = `${environment.host_registrarSistema}/api/departamento`;
  constructor(private http: HttpClient) { }

  getAllDepartamentosActivos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/activos`);
  }

  getAllReclamosDeptoUsuario (idUsuario: number): Observable<any> {
    return this.http.get(`${this.host}/departamentosUsuarios/${idUsuario}`);
  }
}

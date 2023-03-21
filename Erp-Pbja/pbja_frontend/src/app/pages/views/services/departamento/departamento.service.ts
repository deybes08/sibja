import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Departamento } from './../../../../entities/departamento';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class DepartamentoService {

  private host=`${environment.host_registrarSistema}/api/departamento`;

  constructor(private http: HttpClient) { }

  getAllDepartamentosActivos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/activos`);
  }
}

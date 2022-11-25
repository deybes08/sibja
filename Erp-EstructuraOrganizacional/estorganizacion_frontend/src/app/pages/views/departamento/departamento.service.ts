import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Departamento } from '../../../entities/Departamento';

@Injectable({
  providedIn: 'root'
})
export class DepartamentoService {

  private host=`${environment.host}/api/departamento`;

  constructor(private http: HttpClient) { }

  getAllDepartamentosActivos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/activos`);
  }
}


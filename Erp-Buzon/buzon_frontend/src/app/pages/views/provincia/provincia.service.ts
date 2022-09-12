import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Departamento} from '../../../entities/Departamento';
import {Observable} from 'rxjs';
import {Provincia} from '../../../entities/Provincia';

@Injectable({
  providedIn: 'root'
})
export class ProvinciaService {

  private host = `${environment.host_registrarSistema}/api/provincia`;
  constructor(private http: HttpClient) { }

  getAllProvinciasActivos(departamento: Departamento): Observable<Provincia[]> {
    return this.http.get<Provincia[]>(`${this.host}/activos/${departamento.idDepartamento}`);
  }
}

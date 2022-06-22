import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Departamento } from '../../../entities/departamento';
import { Provincia } from '../../../entities/Provincia';

@Injectable({
  providedIn: 'root'
})
export class ProvinciaService {

  private host=`${environment.host_registrarSistema}/api/provincia`;

  constructor(private http: HttpClient) { }


  getAllProvinciasActivos(departamento: Departamento): Observable<Provincia[]> {
    return this.http.get<Provincia[]>(`${this.host}/activos/${departamento.idDepartamento}`);
  }
}

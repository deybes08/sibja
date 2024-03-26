import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Provincia } from '../../../../entities/provincia';
import { Departamento as DepartamentoSibja } from '../../../../entities/sibja/departamento';
import { Provincia as ProvinciaSibja } from './../../../../entities/sibja/provincia';

@Injectable({
  providedIn: 'root'
})
export class ProvinciaService {

  private host = `${environment.host}/api/provincia`;
  private hostProvinciaSibja=`${environment.host_registrarSistema}/api/provincia`;
  
  constructor(private http: HttpClient) { }

  getAllProvincias(codigoDepartamento:number): Observable<Provincia[]> {
    if(codigoDepartamento.toString() !== 'undefined')
    return this.http.get<Provincia[]>(`${this.host}/${codigoDepartamento}`);
  }

  getAllProvinciasActivos(departamento: DepartamentoSibja): Observable<ProvinciaSibja[]> {
    return this.http.get<ProvinciaSibja[]>(`${this.hostProvinciaSibja}/activos/${departamento.idDepartamento}`);
  }

}

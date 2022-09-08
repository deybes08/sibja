import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {SucursalEntidadBancaria} from '../../../entities/SucursalEntidadBancaria';

@Injectable({
  providedIn: 'root'
})
export class SucursalEntidadBancariaService {

  private host = `${environment.host}/api/sucursalentidadbancaria`;
  constructor(private http: HttpClient) { }

  buscarSucursal (idDepartamento: number, idEntidadBancaria: number): Observable<SucursalEntidadBancaria[]> {
    return this.http.get<SucursalEntidadBancaria[]>(`${this.host}/buscar/${idDepartamento}/${idEntidadBancaria}`);
  }
}

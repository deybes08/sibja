import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {EntidadBancaria} from '../../../entities/EntidadBancaria';
import {map, tap} from 'rxjs/operators';
import {SucursalEntidadBancaria} from '../../../entities/SucursalEntidadBancaria';

@Injectable({
  providedIn: 'root'
})
export class EntidadBancariaService {

  private host = `${environment.host}/api/entidadbancaria`;
  constructor(private http: HttpClient) { }

  getAllEntidades(): Observable<EntidadBancaria[]> {
    return this.http.get<EntidadBancaria[]>(`${this.host}/listar`);
  }


}

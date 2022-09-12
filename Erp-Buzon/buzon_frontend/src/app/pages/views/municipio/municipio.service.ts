import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Provincia} from '../../../entities/Provincia';
import {Municipio} from '../../../entities/Municipio';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host = `${environment.host_registrarSistema}/api/municipio`;
  constructor(private http: HttpClient) { }

  getAllMunicipiosActivos(provincia: Provincia): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/activos/${provincia.idProvincia}`);
  }
}

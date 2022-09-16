import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {TipoPermiso} from '../../../entities/TipoPermiso';

@Injectable({
  providedIn: 'root'
})
export class TipoPermisoService {

  private host = `${environment.host}/api/tipo-permiso`;

  constructor(private http: HttpClient) { }

  getAllTipoPermisos(): Observable<TipoPermiso[]> {
    return this.http.get<TipoPermiso[]>(this.host);
  }

  getTipoPermisoById(id: number): Observable<TipoPermiso> {
    return this.http.get<TipoPermiso>(`${this.host}/${id}`);
  }

}

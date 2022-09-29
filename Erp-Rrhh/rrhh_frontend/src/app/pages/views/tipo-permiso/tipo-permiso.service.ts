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

  getAllTipoPermisosPaginados(valor: string, pagina: number): Observable<any> {
    return this.http.get<any>(`${this.host}/listar/${pagina}/${valor}`);
  }

  getTipoPermisoById(id: number): Observable<TipoPermiso> {
    return this.http.get<TipoPermiso>(`${this.host}/${id}`);
  }

  create(tipoPermiso: TipoPermiso): Observable<TipoPermiso> {
    return this.http.post<TipoPermiso>(`${this.host}/`, tipoPermiso);
  }

  update(tipoPermiso: TipoPermiso): Observable<TipoPermiso> {
    return this.http.put<TipoPermiso>(`${this.host}/${tipoPermiso.idLimitePermitido}`, tipoPermiso);
  }

  delete(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`);
  }

}

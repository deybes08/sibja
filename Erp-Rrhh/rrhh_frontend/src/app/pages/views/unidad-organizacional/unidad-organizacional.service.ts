import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';

@Injectable({
  providedIn: 'root'
})
export class UnidadOrganizacionalService {

  private host = `${environment.host_eo}/api/uo`;

  constructor(private http: HttpClient) { }

  getUnidadOrganizacional(idInfraestructura: number): Observable<UnidadOrganizacional> {
    return this.http.get<UnidadOrganizacional>(`${this.host}/byInfraestructura/${idInfraestructura}`);
  }

  getAllUnidadOrganizacional(): Observable<UnidadOrganizacional[]> {
    return this.http.get<UnidadOrganizacional[]>(this.host);
  }

  getDataUnidadOrganizacional(idMemorandum: number): Observable<UnidadOrganizacional> {
    return this.http.get<UnidadOrganizacional>(`${this.host}/data/${idMemorandum}`);
  }
}

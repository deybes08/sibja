import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {RevisionPermiso} from '../../../entities/RevisionPermiso';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RevisionPermisosService {

  private host = `${environment.host}/api/revisionPermiso`;

  constructor(private http: HttpClient) { }

  createRevisionPermiso(revision: any, estado: string): Observable<RevisionPermiso> {
    return this.http.post<RevisionPermiso>(`${this.host}/${estado}`, revision);
  }

  findByIdJustificacion(id: number): Observable<RevisionPermiso> {
    return this.http.get<RevisionPermiso>(`${this.host}/justificacion/${id}`);
  }
}

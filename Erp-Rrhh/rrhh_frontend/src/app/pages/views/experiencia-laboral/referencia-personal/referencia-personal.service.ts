import { Injectable } from '@angular/core';
import {environment} from '../../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {ReferenciaPersonal} from '../../../../entities/ReferenciaPersonal';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ReferenciaPersonalService {

  private host = `${environment.host}/api/referencia-personal`;

  constructor(private http: HttpClient) { }

  create(referenciaPersonal: ReferenciaPersonal): Observable<ReferenciaPersonal> {
    return this.http.post<ReferenciaPersonal>(`${this.host}`, referenciaPersonal);
  }

  update(id: number, referenciaPersonal: ReferenciaPersonal): Observable<ReferenciaPersonal> {
    return this.http.put<ReferenciaPersonal>(`${this.host}/${id}`, referenciaPersonal);
  }

  delete(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`);
  }

  findByIdExperienciaLaboral(idExperiencialLaboral: number): Observable<ReferenciaPersonal[]> {
    return this.http.get<ReferenciaPersonal[]>(`${this.host}/experiencia/${idExperiencialLaboral}`);
  }
}

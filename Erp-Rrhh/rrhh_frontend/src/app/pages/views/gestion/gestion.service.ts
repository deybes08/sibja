import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Gestion } from '../../../entities/gestion';

@Injectable({
  providedIn: 'root'
})
export class GestionService {

  private host=`${environment.host_registrarSistema}/api/gestion`;

  constructor(private http: HttpClient) { }

  getGestion(): Observable<Gestion> {
    return this.http.get<Gestion>(`${this.host}/vigente`);
  }

  getAllGestion(): Observable<Gestion[]> {
    return this.http.get<Gestion[]>(this.host);
  }
}

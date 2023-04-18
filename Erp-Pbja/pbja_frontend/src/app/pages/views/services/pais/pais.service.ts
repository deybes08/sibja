import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Pais } from './../../../../entities/pais';

@Injectable({
  providedIn: 'root'
})
export class PaisService {

  private host = `${environment.host_registrarSistema}/api/pais`;

  constructor(private http: HttpClient) { }

  getAllPais(): Observable<Pais[]> {
    return this.http.get<Pais[]>(`${this.host}/habilitados`);
  }
}

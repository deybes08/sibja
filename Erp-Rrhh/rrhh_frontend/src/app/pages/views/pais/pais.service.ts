import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { Pais } from '../../../entities/Pais';

@Injectable({
  providedIn: 'root'
})
export class PaisService {

  private host = `${environment.host_registrarSistema}/api/pais`;

  constructor(private http: HttpClient) { }

  getAllPaisHabilitados(): Observable<Pais[]> {
    return this.http.get<Pais[]>(`${this.host}/habilitados`);
  }
}

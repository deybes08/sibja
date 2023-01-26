import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { TempInaguracion } from '../../../../entities/TempInaguracion';

@Injectable({
  providedIn: 'root'
})
export class TableroDepartamentoService {

  private host = `${environment.host}/api/tempInaguracion`;

  constructor(private http: HttpClient) { }

  getAllInaguracionActiva(gestion: string): Observable<TempInaguracion[]> {
    return this.http.get<TempInaguracion[]>(`${this.host}/activos/${gestion}`);
  }
}

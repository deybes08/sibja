import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { TipoActividad } from '../../../../entities/brigadas/TipoActividad';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TipoActividadService {

  private host = `${environment.host}/api/tipoActividad`;

  constructor(private http: HttpClient) { }

  getAllTipoActivityEnable(): Observable<TipoActividad[]> {
    return this.http.get<TipoActividad[]>(`${this.host}/enable`);
  }

  getAllTipoActivityEnableEdith(): Observable<TipoActividad[]> {
    return this.http.get<TipoActividad[]>(`${this.host}/enable/edith`);
  }
}

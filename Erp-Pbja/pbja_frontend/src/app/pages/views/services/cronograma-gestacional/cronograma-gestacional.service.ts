import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CronograGestacionalService {

  private host = `${environment.host}/api/cronogramaGestacional`;

  constructor(private http: HttpClient) { }

  getCronograma(fechaControl: string, fechaUltimaMenstruacion: string): Observable<any> {
    return this.http.get<any>(`${this.host}/${fechaControl}/${fechaUltimaMenstruacion}`);
  }

}

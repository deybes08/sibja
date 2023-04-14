import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class CondicionlaboralService {

  private host = `${environment.host_rrhh}/api/condicionlaboral`;

  constructor(private http: HttpClient) { }

  getCondicionLaboral(idFilePersonal:number): Observable<any> {
    return this.http.get<any>(`${this.host}/activo/${idFilePersonal}`);
  }
}

import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class reportesUsuarioService {
  private host = `${environment.host}/api/reportesUsuarios`;

  constructor(private http: HttpClient) { }

  getReporteUsuarioPdf(usuariomedico: string): Observable<any> {
    return this.http.get<any>(`${this.host}/${usuariomedico}`, httpOptionsPDF);
  }
}

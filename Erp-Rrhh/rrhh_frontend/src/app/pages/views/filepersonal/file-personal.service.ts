import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {FilePersonal} from '../../../entities/filepersonal';
import {ParametrosReporteFilePersonal} from '../../../parametros/ParametrosReporteFilePersonal';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class FilePersonalService {

  private host = `${environment.host}/api/filepersonal`;
  constructor(private http: HttpClient) { }

  getFilePersonalUsuario(idUsuario: number): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(`${this.host}/${idUsuario}`);
  }

  getReporteFilePersonal(parametrosReporte: ParametrosReporteFilePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte`, parametrosReporte, httpOptionsPDF);
  }

  getFilePersonalByIdPersona(idPersona: number): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(`${this.host}/bypersona/${idPersona}`);
  }
}

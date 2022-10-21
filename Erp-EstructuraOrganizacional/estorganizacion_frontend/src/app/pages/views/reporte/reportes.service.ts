import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Parametro } from '../../../entities/parametros/parametro';
import { httpOptionsPDF } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReportesService {

  private host = `${environment.host_local}/api/reporte`;
  
  constructor(private http: HttpClient) { }

  postReporteEscalaSalarialPdf(parametro: Parametro): Observable<any> {
    return this.http.post<any>(`${this.host}/escalaSalarial`, parametro, httpOptionsPDF);
  }
}

import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteNacionalGraficoService {

  private host = `${environment.host}/api/reporte`;

  constructor(private http: HttpClient) { }

  postReporteNuevasInscritasGraficoPdf(parametro: NuevasInscritas): Observable<any> {
    return this.http.post<any>(`${this.host}/nacionalGrafico`, parametro, httpOptionsPDF);
  }

  postReporteNuevasInscritasGraficoExcelPlano(parametro: NuevasInscritas): Observable<any> {
    return this.http.post<any>(`${this.host}/nacionalPlano`, parametro, httpOptionsPDF);
  }
}

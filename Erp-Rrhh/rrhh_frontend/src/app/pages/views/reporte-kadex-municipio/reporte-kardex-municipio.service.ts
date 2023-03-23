import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { httpOptionsPDF } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteKardexMunicipioService {

  private host = `${environment.host}/api/reporte`;
  
  constructor(private http: HttpClient) { }

  postReporteEscalaSalarialPdf(idPersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/asignacionMunicipio/${idPersona}`, httpOptionsPDF);
  }
}

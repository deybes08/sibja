import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteBancarizacionBeneficiariaService {
  private host = `${environment.host}/api/reportesBeneficiarios`;

  constructor(private http: HttpClient) { }

  getReporteBancarizacionBeneficiariaPdf(observacion: string, busqueda:string): Observable<any> {
    return this.http.get<any>(`${this.host}/${observacion}/${busqueda}`, httpOptionsPDF);
  }
}

import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteBeneficiariaService {

  private host = `${environment.host}/api/beneficiario`;
  
  constructor(private http: HttpClient) { }

  getReporteBeneficiariaPdf(id:Number): Observable<any> {
    return this.http.get<any>(`${this.host}/beneficiarioPDF/${id}`, httpOptionsPDF);
  }
}

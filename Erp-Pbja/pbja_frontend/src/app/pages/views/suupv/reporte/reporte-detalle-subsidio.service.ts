import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteDetalleSubsidioService {

  private host = `${environment.host}/api/detalleSubsidio`;
  
  constructor(private http: HttpClient) { }

  getReporteDetalleSubsidioPdf(idSubsidio:number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idSubsidio}`, httpOptionsPDF);
  }
}

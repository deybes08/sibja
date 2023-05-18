import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReporteTicketService {

  private host = `${environment.host}/api/ticketSubsidio`;
  
  constructor(private http: HttpClient) { }

  getReporteTicketSubsidioPdf(idPaqueteHabilitado:number, idSubsidio: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idPaqueteHabilitado}/${idSubsidio}`, httpOptionsPDF);
  }
}

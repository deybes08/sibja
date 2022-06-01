import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { ActivacionPagosDTO } from '../../../entities/activacionPagosDTO';
import { ActivacionPagosDTOMes } from '../../../entities/activacionPagosDTOMes';

@Injectable({
  providedIn: 'root'
})
export class HomeService {

  private host = `${environment.host}/api/activacionpagos`;
  
  constructor(private http: HttpClient) { }

  getpagosSintesis(fechaInicio:string,fechaFin:string): Observable<ActivacionPagosDTO[]> {
    return this.http.get<ActivacionPagosDTO[]>(`${this.host}/pagosSintesis/${fechaInicio}/${fechaFin}`);
  }

  getacivacionSintesis(fechaInicio:string,fechaFin:string): Observable<ActivacionPagosDTO[]> {
    return this.http.get<ActivacionPagosDTO[]>(`${this.host}/acivacionSintesis/${fechaInicio}/${fechaFin}`);
  }

  getacivacionSintesisxMes(fechaInicio:string,fechaFin:string): Observable<ActivacionPagosDTOMes[]> {
    return this.http.get<ActivacionPagosDTOMes[]>(`${this.host}/acivacionSintesisxMes/${fechaInicio}/${fechaFin}`);
  }

}

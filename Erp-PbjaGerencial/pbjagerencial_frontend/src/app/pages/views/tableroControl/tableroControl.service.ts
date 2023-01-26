import { GestionDeptosActivados } from './../../../entities/gestionDeptosActivados';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { ActivacionPagosDTO } from '../../../entities/activacionPagosDTO';
import { ActivacionPagosDTOMes } from '../../../entities/activacionPagosDTOMes';
import { ActivacionPagosMontosDTO } from '../../../entities/activacionPagosMontosDTO';
import { MadresMenoresInscDTO } from '../../../entities/madresMenoresInscDTO';

@Injectable({
  providedIn: 'root'
})
export class TableroControlService {

  private host = `${environment.host}/api/activacionpagos`;
  
  private hostMadresMenores = `${environment.host}/api/madresMenores`;

  private hostpresupuesto = `${environment.host}/api/presupuestoActivacionDeptos`;
  
  constructor(private http: HttpClient) { }

  getpagosSintesis(fechaInicio:string,fechaFin:string,depto:string): Observable<ActivacionPagosDTO[]> {
    return this.http.get<ActivacionPagosDTO[]>(`${this.host}/pagosSintesis/${fechaInicio}/${fechaFin}/${depto}`);
  }

  getacivacionSintesis(fechaInicio:string,fechaFin:string): Observable<ActivacionPagosDTO[]> {
    return this.http.get<ActivacionPagosDTO[]>(`${this.host}/acivacionSintesis/${fechaInicio}/${fechaFin}`);
  }

  getacivacionSintesisxMes(fechaInicio:string,fechaFin:string,depto:string): Observable<ActivacionPagosDTOMes[]> {
    return this.http.get<ActivacionPagosDTOMes[]>(`${this.host}/acivacionSintesisxMes/${fechaInicio}/${fechaFin}/${depto}`);
  }

  getactivacionPagosMontos(fechaInicio:string,fechaFin:string,depto:string): Observable<ActivacionPagosMontosDTO[]> {
    return this.http.get<ActivacionPagosMontosDTO[]>(`${this.host}/activacionPagosMontos/${fechaInicio}/${fechaFin}/${depto}`);
  }

  getmadresMenoresInscritos(fechaInicio:string,fechaFin:string,depto:string): Observable<MadresMenoresInscDTO[]> {
    return this.http.get<MadresMenoresInscDTO[]>(`${this.hostMadresMenores}/madresMenoresInscritos/${fechaInicio}/${fechaFin}/${depto}`);
  }
  
  getpresupuestoActivacionDeptos(gestion:number): Observable<GestionDeptosActivados[]> {
    return this.http.get<GestionDeptosActivados[]>(`${this.hostpresupuesto}/${gestion}`);
  }

}

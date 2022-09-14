import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {Reclamo} from '../../../entities/Reclamo';
import {Observable, throwError} from 'rxjs';
import {HttpClient} from '@angular/common/http';
import {ParametrosReporte} from '../../../parametros/ParametrosReporte';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ReclamoService {

  private host = `${environment.host}/api/reclamo`;
  constructor(private http: HttpClient) { }

  updateReclamo(reclamo: Reclamo): Observable<Reclamo> {
    return this.http.put<Reclamo>(`${this.host}/${reclamo.idReclamo}`, reclamo);
  }

  getReporteReclamoBancaria(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte/bancaria`, parametrosReporte, httpOptionsPDF);
  }

  getReporteReclamoSedem(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte/sedem`, parametrosReporte, httpOptionsPDF);
  }

  getReporteReclamoBancariaExcel(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte/bancaria-excel`, parametrosReporte, httpOptionsPDF);
  }

  getReporteReclamoSedemExcel(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte/sedem-excel`, parametrosReporte, httpOptionsPDF);
  }
 }

import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { Observable } from 'rxjs';
import { SumatoriaDto } from '../../../entities/Dto/SumatoriaDto';

@Injectable({
  providedIn: 'root'
})
export class MarcadosCbService {

  private host_appReloj=`${environment.host_appReloj}/api`;
  
  constructor(private http: HttpClient) { }

  getAllMarcadosProcesadosByPersona(fechaInicio: string, fechaFin: string, empCode: string): Observable<AsistenciaDto[]> {
    return this.http.get<AsistenciaDto[]>(`${this.host_appReloj}/iclockTransaction/asistenciaProcesadaCB/${fechaInicio}/${fechaFin}/${empCode}`);
  }

  getSincronizarDatos(): Observable<any> {
    return this.http.get<any>(`${this.host_appReloj}/iclockTransaction/sincronizarCB`);
  }

  getSumatoriaMarcaldoCB(fechaInicio: string, fechaFin: string, empCode: string): Observable<SumatoriaDto> {
    return this.http.get<SumatoriaDto>(`${this.host_appReloj}/sumatoria/cb/${fechaInicio}/${fechaFin}/${empCode}`);
  }
}

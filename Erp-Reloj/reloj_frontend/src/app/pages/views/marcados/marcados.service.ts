import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { SumatoriaDto } from '../../../entities/Dto/SumatoriaDto';

@Injectable({
  providedIn: 'root'
})
export class MarcadosService {

  private host_appReloj=`${environment.host_appReloj}/api`;
  
  constructor(private http: HttpClient) { }

  getAllMarcadosByPersona(empCode: string, fechaInicio: string, fechaFin: string): Observable<IclockTransaction[]> {
    return this.http.get<IclockTransaction[]>(`${this.host_appReloj}/iclockTransaction/${empCode}/${fechaInicio}/${fechaFin}`);
  }

  getAllMarcadosProcesadosByPersona(fechaInicio: string, fechaFin: string, empCode: string): Observable<AsistenciaDto[]> {
    return this.http.get<AsistenciaDto[]>(`${this.host_appReloj}/iclockTransaction/asistenciaProcesada/${fechaInicio}/${fechaFin}/${empCode}`);
  }

  getSumatoriaMarcaldoNLP(fechaInicio: string, fechaFin: string, empCode: string): Observable<SumatoriaDto> {
      return this.http.get<SumatoriaDto>(`${this.host_appReloj}/sumatoria/nlp/${fechaInicio}/${fechaFin}/${empCode}`);
  }
}

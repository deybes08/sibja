import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';

@Injectable({
  providedIn: 'root'
})
export class MarcadosSpService {

  private host_appReloj=`${environment.host_appReloj}/api`;
  
  constructor(private http: HttpClient) { }

  getAllMarcadosProcesadosByPersona(fechaInicio: Date, fechaFin: Date, empCode: string): Observable<AsistenciaDto[]> {
    return this.http.get<AsistenciaDto[]>(`${this.host_appReloj}/iclockTransaction/asistenciaProcesadaSp/${fechaInicio}/${fechaFin}/${empCode}`);
  }

  getSincronizarDatos(): Observable<any> {
    return this.http.get<any>(`${this.host_appReloj}/iclockTransaction/sincronizarPs`);
  }
}

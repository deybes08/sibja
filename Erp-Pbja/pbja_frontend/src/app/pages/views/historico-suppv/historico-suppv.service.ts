import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { PersonaSuppvHistoricoSqlServer } from '../../../entities/PersonaSuppvHistoricoSqlServer';
import { Observable, throwError } from 'rxjs';
import { PersonaSuppvHistoricoPostgres } from '../../../entities/PersonaSuppvHistoricoPostgres';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { PaqueteHabiltiadoSuppvHistorico } from '../../../entities/PaqueteHabiltiadoSuppvHistorico';
import { PuntoDistribucionHistorico } from '../../../entities/PuntoDistribucionHistorico';
import { ParametroReporteHistorico } from '../../../entities/ParametroReporteHistorico';
import { httpOptionsPDF } from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class HistoricoSuppvService {

  private host = `${environment.host}/api`;
  
  constructor(private http: HttpClient) { }

  getPaquetesHabilitadosByPersona(id: number): Observable<PaqueteHabiltiadoSuppvHistorico[]> {
    return this.http.get<PaqueteHabiltiadoSuppvHistorico[]>(`${this.host}/paqueteHistorico/persona/${id}`);
  }

  getPaquetesHabilitadosByUsuario(): Observable<PaqueteHabiltiadoSuppvHistorico[]> {
    return this.http.get<PaqueteHabiltiadoSuppvHistorico[]>(`${this.host}/paqueteHistorico/usuario`);
  }

  getBuscarPersonaSqlServer(buscar: string): Observable<PersonaSuppvHistoricoSqlServer[]> {
      return this.http.get<PersonaSuppvHistoricoSqlServer[]>(`${this.host}/personaHistoricoSuppvSqlServer/${buscar}`);
  }

  getBuscarPersonaPostgres(buscar: string): Observable<PersonaSuppvHistoricoPostgres[]> {
    return this.http.get<PersonaSuppvHistoricoPostgres[]>(`${this.host}/personaHistoricoSuppvPostgres/${buscar}`);
  }

  getPuntoDistribucionHistorico(): Observable<PuntoDistribucionHistorico[]> {
    return this.http.get<PuntoDistribucionHistorico[]>(`${this.host}/puntoDistribucionHistorico`);
  }

  createPuntoDistribucion(puntoDistribucionHistorico: PuntoDistribucionHistorico): Observable<any> {
    return this.http.post<any>(`${this.host}/puntoDistribucionHistorico`, puntoDistribucionHistorico).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createPersona(personaHistoricoSuppvPostgres: PersonaSuppvHistoricoPostgres): Observable<any> {
    return this.http.post<any>(`${this.host}/personaHistorico`, personaHistoricoSuppvPostgres).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createPaquete(paqueteHabilitado: PaqueteHabiltiadoSuppvHistorico): Observable<any> {
    return this.http.post<any>(`${this.host}/paqueteHistorico`, paqueteHabilitado).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDetallePaqueteHabilitadoByUsuario(parametroReporteHistorico: ParametroReporteHistorico): Observable<any> {
    return this.http.post<any>(`${this.host}/paqueteHabilitadoHistorico`,parametroReporteHistorico, httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
    );
  }

  getDetallePaqueteHabilitadoResumenByUsuario(parametroReporteHistorico: ParametroReporteHistorico): Observable<any> {
    return this.http.post<any>(`${this.host}/paqueteHabilitadoHistorico/resumen`,parametroReporteHistorico, httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
    );
  }

  getDetallePaqueteHabilitadoByUsuarioExcel(parametroReporteHistorico: ParametroReporteHistorico): Observable<any> {
    return this.http.post<any>(`${this.host}/paqueteHabilitadoHistoricoExcel`,parametroReporteHistorico, httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
    );
  }
}

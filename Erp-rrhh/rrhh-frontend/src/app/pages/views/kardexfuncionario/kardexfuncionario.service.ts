import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { map, tap } from 'rxjs/operators';
import { host_rrhh } from '../../../config/constantes';
import { KardexAsistencia } from '../../../entities/kardexasistencia';

@Injectable({
  providedIn: 'root'
})
export class KardexfuncionarioService {

  private host_rrhh=`${host_rrhh}/api/kardex/asistencia`;

  constructor(private http: HttpClient) { }

  getKardexAsistenciaByFecha(page: number, idpersona: number, fechaInicio: Date, fechaFin: Date): Observable<any> {
    return this.http.get(`${this.host_rrhh}/${page}/${idpersona}/${fechaInicio}/${fechaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(empleado => {});
      })
    );
  }

  getKardexAsistenciaByHora(page: number, idpersona: number, horaInicio: Date, horaFin: Date): Observable<any> {
    return this.http.get(`${this.host_rrhh}/page/${page}/${idpersona}/${horaInicio}/${horaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(empleado => {});
      })
    );
  }

  getKardexAsistenciaByFechaHora(page: number, idpersona: number, fechaInicio: Date, fechaFin: Date, horaInicio: Date, horaFin: Date): Observable<any> {
    console.log("estoy aqui");
    return this.http.get(`${this.host_rrhh}/${page}/${idpersona}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(empleado => {});
      })
    );
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { KardexAsistencia } from '../../../entities/kardexasistencia';

@Injectable({
  providedIn: 'root'
})
export class KardexpersonalService {
  private host = `${environment.host}/api/kardex/asistencia`;

  constructor(private http: HttpClient) { }

  getKardexAsistenciaByCodigo(page: number, codigo: number): Observable<any> {
    return this.http.get(`${this.host}/codigo/${page}/${codigo}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(kardexAsistencia => {
          return kardexAsistencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      })
    );    
  }

  getKardexAsistenciaByCodigoAndFecha(page: number, codigo: number, fechaInicio: Date, fechaFin: Date): Observable<any> {
    return this.http.get(`${this.host}/codigo/${page}/${codigo}/fecha/${fechaInicio}/${fechaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(kardexAsistencia => {
          return kardexAsistencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      })
    );
  }

  getKardexAsistenciaByCodgioAndHora(page: number, codigo: number, horaInicio: Date, horaFin: Date): Observable<any> {
    return this.http.get(`${this.host}/codigo/${page}/${codigo}/hora/${horaInicio}/${horaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(kardexAsistencia => {
          return kardexAsistencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      })
    );
  }

  getKardexAsistenciaByCodigoAndFechaAndHora(page: number, codigo: number, fechaInicio: Date, fechaFin: Date, horaInicio: Date, horaFin: Date): Observable<any> {    
    return this.http.get(`${this.host}/codigo/${page}/${codigo}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}`).pipe(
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

  getKardexAsistenciaByFecha(page: number, fechaInicio: Date, fechaFin: Date): Observable<any> {
    console.log(`${this.host}/${page}/${fechaInicio}/${fechaFin}`);
    return this.http.get(`${this.host}/${page}/${fechaInicio}/${fechaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(kardexAsistencia => {
          return kardexAsistencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      })
    );
  }

  getKardexAsistenciaByHora(page: number, horaInicio: Date, horaFin: Date): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${horaInicio}/${horaFin}`).pipe(
      tap((response: any) => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      }),
      map((response: any) => {
        (response.content as KardexAsistencia[]).map(kardexAsistencia => {
          return kardexAsistencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexAsistencia[]).forEach(kardexAsistencia => {});
      })
    );
  }
}

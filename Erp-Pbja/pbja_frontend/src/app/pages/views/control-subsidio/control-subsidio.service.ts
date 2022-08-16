import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { ControlSubsidio } from '../../../entities/ControlSubsidio';
import { formatdatepicker } from '../../../config/constantes';
import { RangoFechaPaquete } from '../../../parametros/RangoFechaPaquete';
@Injectable({
  providedIn: 'root'
})
export class ControlSubsidioService {

  
  private host = `${environment.host}/api/controlSubsidio`;

  constructor(private http: HttpClient) { }

  formatdatepicker = formatdatepicker;

  getAllControlSubsidio(): Observable<ControlSubsidio[]> {
    return this.http.get<ControlSubsidio[]>(this.host);
  }

  createControlSubsidio(controlSubsidio: ControlSubsidio): Observable<any> {
    return this.http.post<any>(this.host, controlSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateControlSubsidio(controlSubsidio: ControlSubsidio): Observable<any> {
    return this.http.put<any>(`${this.host}/${controlSubsidio.idControlSubsidio}`, controlSubsidio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteControlSubsidio(controlSubsidio: ControlSubsidio): Observable<any> {
    return this.http.delete<any>(`${this.host}/${controlSubsidio.idControlSubsidio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getCalculaRangoFechasHabilitacion(fum: string, control: string): Observable<any> {
    return this.http.get<any>(`${this.host}/calculaHabilitacion/${fum}/${control}`);
  }
  getGeneraCronogramaSuppv(fum: string): Observable<any> {
    return this.http.get<RangoFechaPaquete>(`${this.host}/cronogramaSuppv/${fum}`);
  }
  getcalculaFechaVigencia(tipoPaquete: Number, control: string): Observable<any> {
    return this.http.get<any>(`${this.host}/calculaVigencia/${tipoPaquete}/${control}`);
  }
}

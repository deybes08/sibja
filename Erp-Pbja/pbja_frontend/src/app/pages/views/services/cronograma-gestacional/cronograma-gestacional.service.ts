import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { CronogramaGestacional } from '../../../../entities/suppv/cronogramaGestacional';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class CronograGestacionalService {

  private host = `${environment.host}/api/cronogramaGestacional`;

  constructor(private http: HttpClient) { }

  getCronograma(fechaControl: string, fechaUltimaMenstruacion: string): Observable<any> {
    return this.http.get<any>(`${this.host}/${fechaControl}/${fechaUltimaMenstruacion}`);
  }

  createCronograma(cronograma: CronogramaGestacional, id: number): Observable<any> {
    return this.http.post<any>(`${this.host}/${id}`, cronograma).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getRangoPaquete(id:number): Observable<any> {
    return this.http.get<any>(`${this.host}/findRangoPaquete/${id}`);
  }

  getCronogramaxTipo(fechaControl: string, fechaUltimaMenstruacion: string, tipo: string): Observable<any> {
    return this.http.get<any>(`${this.host}/Tipo/${fechaControl}/${fechaUltimaMenstruacion}/${tipo}`);
  }

}

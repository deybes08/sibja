import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap  } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { Actividad } from '../../../../entities/brigadas/actividad';
import { ParameterBrigade } from '../../../../entities/Parametros/ParameterBrigade';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ActividadService {

  private host = `${environment.host}/api/actividad`;

  private hostReportes = `${environment.host}/api/reporte`;

  constructor(private http: HttpClient) { }

  private meses = [
    "ENERO", "FEBRERO", "MARZO", "ABRIL", "MAYO", "JUNIO",
    "JULIO", "AGOSTO", "SEPTIEMBRE", "OCTUBRE", "NOVIEMBRE", "DICIEMBRE"
  ];

  obtenerMesesRestantes(): { mes: string }[] {
    const mesActual = new Date().getMonth();
    return this.meses.slice(mesActual).map(mes => ({ mes }));
  }

  getAllActividad(parameterBrigade: ParameterBrigade): Observable<any> {
    return this.http.post(`${this.host}/search`, parameterBrigade).pipe(
      tap((response: any) => {
        (response.content as Actividad[]).forEach(actividad => {});
      }),
      map((response: any) => {
        (response.content as Actividad[]).map(actividad => {
          return actividad;
        });
        return response;
      }),
      tap(response => {
        (response.content as Actividad[]).forEach(actividad => {});
      })
    );
  }

  getActividadId(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  finishActivity(actividad: Actividad): Observable<any> {
    return this.http.put<any>(`${this.host}/finish/${actividad.idActividad}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  cancelActivity(actividad: Actividad): Observable<any> {
    return this.http.put<any>(`${this.host}/cancel/${actividad.idActividad}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateActivity(actividad: Actividad): Observable<any> {
    return this.http.put<any>(`${this.host}/update/${actividad.idActividad}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateActivityInformatico(actividad: Actividad): Observable<any> {
    return this.http.put<any>(`${this.host}/updateInformatico/${actividad.idActividad}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteActividad(actividad: Actividad): Observable<any> {
    return this.http.delete<any>(`${this.host}/${actividad.idActividad}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createActividad(actividad: Actividad): Observable<any> {
    return this.http.post<any>(`${this.host}`, actividad).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
  
  getReporteActividad(id:number, tipo:string): Observable<any> {
    return this.http.get<any>(`${this.hostReportes}/reportesActividad/${id}/${tipo}`, httpOptionsPDF);
  }

  getReporteActividadBrigada(id:number, tipo:string): Observable<any> {
    return this.http.get<any>(`${this.hostReportes}/reportesActividadBrigada/${id}/${tipo}`, httpOptionsPDF);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { httpOptionsPDF } from '../../../../config/constantes';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';

@Injectable({
  providedIn: 'root'
})
export class PlanificacionService {

  private host = `${environment.host}/api/planificacion`;
  
  constructor(private http: HttpClient) { }

  getMadresInscritas(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/MadresInscritas`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getReporteMadresCPN(parametrosReporte:ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/Departamentos/`,parametrosReporte,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

}

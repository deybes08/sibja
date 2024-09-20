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
export class ReportesService {

  private host = `${environment.host}/api/reportePaquetesSuppv`;
  
    constructor(private http: HttpClient) { }
  
    getPaquetesHabilitadosBeneficiaria(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/PaquetesHabilitadosBeneficiaria`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getPaquetesEntregadosBeneficiaria(parametrosReporte:ParametrosReporte): Observable<any> {
      console.log("parametros",parametrosReporte)
      return this.http.post<any>(`${this.host}/PaquetesEntregadosBeneficiaria`,parametrosReporte,httpOptionsPDF).pipe(

        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
    /*Excel bruto*/

    getPaquetesHabilitadosBeneficiariaExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/PaquetesHabilitadosBeneficiariaExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    getPaquetesEntregadosBeneficiariaExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/PaquetesEntregadosBeneficiariaExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

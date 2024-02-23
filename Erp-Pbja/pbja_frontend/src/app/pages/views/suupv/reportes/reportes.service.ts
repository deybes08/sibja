import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { httpOptionsPDF } from '../../../config/constantes';
import { ParametrosReporte } from '../../../entities/parametrosReporte';

@Injectable({
  providedIn: 'root'
})
export class ReportesService {

  private host = `${environment.host}/api/seguimientoActPag`;
  
    constructor(private http: HttpClient) { }
  
    getSeguimientoActPagGeneral(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/general`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }

    /*Excel bruto*/

    getSeguimientoActPagGeneralExcel(parametrosReporte:ParametrosReporte): Observable<any> {
      return this.http.post<any>(`${this.host}/generalExcel`,parametrosReporte,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

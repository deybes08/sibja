import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { CataActividad } from '../../../../entities/CataActividad';
import { Observable, throwError } from 'rxjs';
import { ParametroActividadDTO } from '../../../../entities/dto/ParametroActividadDTO';
import { catchError } from 'rxjs/operators';

import Swal from 'sweetalert2';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ActividadesService {

  private host = `${environment.host}/api`;
    
    constructor(private http: HttpClient) { }
  
    getAllActividadesActivos(): Observable<CataActividad[]> {
      return this.http.get<CataActividad[]>(`${this.host}/cataActividad`);
    }

    getReporteActividades(parametroReporte: ParametroActividadDTO): Observable<any> {
      return this.http.post<any>(`${this.host}/actividades/departamento`,parametroReporte, httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.mensaje);
          Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

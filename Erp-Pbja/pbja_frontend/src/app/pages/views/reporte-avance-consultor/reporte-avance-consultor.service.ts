import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { catchError } from 'rxjs/operators';
import { Observable, throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { httpOptionsPDF } from '../../../config/constantes';
import { ParametrosReporte } from '../../../entities/parametrosReporte';

@Injectable({
  providedIn: 'root'
})
export class ReporteAvanceConsultorService {

  private host = `${environment.host}/api/paqueteHabilitadoHistorico/avance`;
  
  constructor(private http: HttpClient) { }

  getRegistroPaqueteGrafico(): Observable<any> {
      return this.http.get<any>(`${this.host}`,httpOptionsPDF).pipe(
        catchError(e=>{
          console.log(e.error.error);
          Swal.fire('Error al Obtener el Reporteeee',e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
}

import { HttpClient, HttpEvent, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class PlanificacionService {

  private host = `${environment.host}/api/reporte`;
  
  constructor(private http: HttpClient) { }

  getMadresInscritas(tipo:string): Observable<any> {
    return this.http.get<any>(`${this.host}/Departamentos/${tipo}`,httpOptionsPDF).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener el Reporte',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

}

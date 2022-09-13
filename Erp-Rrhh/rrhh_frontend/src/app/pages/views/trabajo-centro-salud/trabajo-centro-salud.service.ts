import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import { TrabajoCentroSalud } from '../../../entities/TrabajoCentroSalud';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TrabajoCentroSaludService {

  private host = `${environment.host}/api/trabajoCentroSalud`;

  constructor(private http: HttpClient) { }

  getAllCentrosSaludAsignados(asignacionCentroSalud: AsignacionCentroSalud): Observable<TrabajoCentroSalud[]> {
    return this.http.get<TrabajoCentroSalud[]>(`${this.host}/asignados/${asignacionCentroSalud.idAsignacionCentroSalud}`);
  }

  createTrabajoCentroSalud(trabajoCentroSalud: TrabajoCentroSalud): Observable<any> {
    return this.http.post<any>(this.host, trabajoCentroSalud).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTrabajoCentroSalud(trabajoCentroSalud: TrabajoCentroSalud):Observable<any>{
    return this.http.put<any>(`${this.host}/${trabajoCentroSalud.idTrabajoCentroSalud}`, trabajoCentroSalud).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }
}

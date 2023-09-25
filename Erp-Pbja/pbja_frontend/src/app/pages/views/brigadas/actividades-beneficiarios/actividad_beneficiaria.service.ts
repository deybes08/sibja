import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap  } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { ActividadBeneficiariaDTO } from '../../../../entities/brigadas/actividadBeneficiariaDTO';
@Injectable({
  providedIn: 'root'
})
export class ActividadBeneficiariaService {

  private host = `${environment.host}/api/actividadBeneficiaria`;

  constructor(private http: HttpClient) { }

  getActividadBeneficiariaActividad(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createActividadBeneficiaria(actividadBeneficiaria: ActividadBeneficiariaDTO): Observable<any> {
    console.log(actividadBeneficiaria);
    return this.http.post<any>(`${this.host}`, actividadBeneficiaria);
  }  

  deleteActividadBeneficiaria(id:number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
  
}

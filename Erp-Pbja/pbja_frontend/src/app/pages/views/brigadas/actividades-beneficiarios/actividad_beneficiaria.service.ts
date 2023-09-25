import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap  } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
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
  
}

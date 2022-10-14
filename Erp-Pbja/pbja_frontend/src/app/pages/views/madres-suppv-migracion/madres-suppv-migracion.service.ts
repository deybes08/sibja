import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { MadresSuppvMigracion } from '../../../entitiesSecondary/MadresSuppvMigracion';

@Injectable({
  providedIn: 'root'
})
export class MadresSuppvMigracionService {

  private host = `${environment.host}/api/madresSuppvMigracion`;

  constructor(private http: HttpClient) { }

  getbuscaGestanteSuppvMigrado(idMadre: Number): Observable<MadresSuppvMigracion[]> {
    return this.http.get<MadresSuppvMigracion[]>(`${this.host}/buscaGestanteSuppv/${idMadre}`);
  }

  updateGestanteSuppvMigrado(idMadreSuppv: Number, idMadre: Number): Observable<any> {
    return this.http.put<any>(`${this.host}/${idMadreSuppv}/${idMadre}`, null).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

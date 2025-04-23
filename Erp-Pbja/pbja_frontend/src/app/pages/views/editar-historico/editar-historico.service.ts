import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { MotivoEditarPersona } from '../../../entities/MotivoEditarPersona';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { MotivoEditarPaquete } from '../../../entities/MotivoEditarPaquete';
import { PersonaSuppvHistoricoPostgres } from '../../../entities/PersonaSuppvHistoricoPostgres';
import { PaqueteHabiltiadoSuppvHistorico } from '../../../entities/PaqueteHabiltiadoSuppvHistorico';

@Injectable({
  providedIn: 'root'
})
export class EditarHistoricoService {

  private host = `${environment.host}/api`;
    
  constructor(private http: HttpClient) { }

  createMotivoEditarPersona(motivoEditarPersona: MotivoEditarPersona): Observable<any> {
    return this.http.post<any>(`${this.host}/personaHistorico/motivoPersona`, motivoEditarPersona).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createMotivoEditarPaquete(motivoEditarPaquete: MotivoEditarPaquete): Observable<any> {
    return this.http.post<any>(`${this.host}/personaHistorico/motivoPaquete`, motivoEditarPaquete).pipe(
      catchError(e => {
        console.log(e.error.error);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePersona(personaPostgres: PersonaSuppvHistoricoPostgres): Observable<any> {
    return this.http.put<any>(`${this.host}/personaHistorico/update/${personaPostgres.id}`, personaPostgres).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePaquete(paquetePostgres: PaqueteHabiltiadoSuppvHistorico): Observable<any> {
    return this.http.put<any>(`${this.host}/paqueteHistorico/update/${paquetePostgres.idPaqueteHabilitado}`, paquetePostgres).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

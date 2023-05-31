import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import { EntregaPaquete } from './../../../../entities/suppv/entregaPaquete';
import { PaqueteHabilitado } from './../../../../entities/suppv/paqueteHabilitado';
import { EntregaPaqueteDTO } from '../../../../entities/suppv/entregaPaqueteDTO';

@Injectable({
  providedIn: 'root'
})
export class EntregaPaqueteService {

  private host = `${environment.host}/api/entregaPaquete`;
  private hostServicioSedem = `${environment.hostServicioSedem}/api/v1/entregaPaquete`;

  constructor(private http: HttpClient) { }

  getAllEntregaPaquete(): Observable<EntregaPaquete[]> {
    return this.http.get<EntregaPaquete[]>(this.host);
  }

  createEntregaPaquete(entregaPaquete: EntregaPaquete): Observable<any> {
    return this.http.post<any>(this.host, entregaPaquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateEntregaPaquete(entregaPaquete: EntregaPaquete): Observable<any> {
    return this.http.put<any>(`${this.host}/${entregaPaquete.idEntregaPaquete}`, entregaPaquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteEntregaPaquete(entregaPaquete: EntregaPaquete): Observable<any> {
    return this.http.delete<any>(`${this.host}/${entregaPaquete.idEntregaPaquete}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getEntregaPaquete(paqueteHabilitado: PaqueteHabilitado): Observable<any> {
    return this.http.get<any>(`${this.host}/paqueteHabilitado/${paqueteHabilitado.idPaqueteHabilitado}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  entregarPaquete(entregaPaqueteDTO: EntregaPaqueteDTO): Observable<any> {
    return this.http.post<any>(`${this.hostServicioSedem}`, entregaPaqueteDTO).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

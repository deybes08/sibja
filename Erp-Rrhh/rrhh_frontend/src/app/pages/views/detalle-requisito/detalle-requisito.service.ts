import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { DetalleRequisito } from '../../../entities/DetalleRequisito';
import { Gestion } from '../../../entities/gestion';
import swal from 'sweetalert2';
import { FilePersonal } from '../../../entities/filepersonal';

@Injectable({
  providedIn: 'root'
})
export class DetalleRequisitoService {

  private host = `${environment.host}/api/detalleRequisito`;

  constructor(private http: HttpClient) { }

  getDetalleRequisitoAsignado(gestion: Gestion): Observable<DetalleRequisito[]> {
    return this.http.get<DetalleRequisito[]>(`${this.host}/asignados/${gestion.idGestion}`);
  }

  getDetalleRequisitoByGestion(gestion: Gestion, page: number): Observable<any> {

    return this.http.get<any>(`${this.host}/page/${page}/${gestion.idGestion}`).pipe(
      tap((response: any) => {
        (response.content as DetalleRequisito[]).forEach(detalleRequisito => {});
      }),
      map((response: any) => {
        (response.content as DetalleRequisito[]).map(detalleRequisito => {
          return detalleRequisito;
        });
        return response;
      }),
      tap(response => {
        (response.content as DetalleRequisito[]).forEach(DetalleRequisito => {});
      })
    );
  }

  createDetalleRequisito(detalleRequisito: DetalleRequisito): Observable<any> {
    return this.http.post<any>(this.host, detalleRequisito).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDetalleRequisito(detalleRequisito: DetalleRequisito): Observable<any> {
    return this.http.put<any>(`${this.host}/${detalleRequisito.idDetalleRequisito}`, detalleRequisito).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
  
  getRequisitosDisponibles(gestion: Gestion, filePersonal: FilePersonal): Observable<DetalleRequisito[]> {
    return this.http.get<DetalleRequisito[]>(`${this.host}/disponible/${gestion.idGestion}/${filePersonal.idFilePersonal}`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
//import { CorresponsabilidadSuppv } from '../../../entitiesSecondary/CorresponsabilidadSuppv';

@Injectable({
  providedIn: 'root'
})
export class CorresponsabilidadSuppvService {

  private host = `${environment.host}/api/corresponsabilidadSuppv`;

  constructor(private http: HttpClient) { }

  //revisar la optencion de datos del sqlserver
  /* getbuscaGestanteSuppvCorresponsabilidad(idGestante: Number): Observable<CorresponsabilidadSuppv[]> {
     return this.http.get<CorresponsabilidadSuppv[]>(`${this.host}/buscarCorresponsabilidad/${idGestante}`);
   }*/

  buscarCorresponsabilidadesMadre(id: number): Observable<any> {

    return this.http.get<any>(`${this.host}/buscarCorresponsabilidadesMadre/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getfindBuscarCorresponsabilidadMadre(id: number, fum: Date, numEmbarzo: number): Observable<any> {
    return this.http.get<any>(`${this.host}/buscarCorresponsabilidadMadre/${id}/${fum}/${numEmbarzo}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Obtener Datos', e.error.mensaje, 'error');
        return throwError(e);
      })
    );;
  }

}

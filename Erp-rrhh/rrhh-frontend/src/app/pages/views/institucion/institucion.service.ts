import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { Institucion } from '../../../entities/institucion';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class InstitucionService {

  private host = `${host_local}/api/institucion`;
  
  constructor(private http: HttpClient) { }

  getAllInstitucion(): Observable<Institucion[]> {
    return this.http.get<Institucion[]>(this.host);
  }

  createInstitucion(institucion: Institucion): Observable<any> {
    return this.http.post<any>(this.host, institucion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateInstucion(institucion: Institucion): Observable<any> {
    return this.http.put<any>(`${this.host}/${institucion.idInstitucion}`, institucion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteInstitucion(institucion: Institucion): Observable<any> {
    return this.http.delete<any>(`${this.host}/${institucion.idInstitucion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

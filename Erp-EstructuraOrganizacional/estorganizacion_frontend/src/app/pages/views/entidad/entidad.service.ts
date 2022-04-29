import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Entidad } from '../../../entities/entidad';

@Injectable({
  providedIn: 'root'
})
export class EntidadService {
  private host = `${environment.host_local}/api/entidad`;
  
  constructor(private http: HttpClient) { }

  getAllEntidad(): Observable<Entidad[]> {
    return this.http.get<Entidad[]>(this.host);
  }

  getEntidad(identidad: number):Observable<any>{
    return this.http.get<any>(`${this.host}/${identidad}`);
  }
  
  createEntidad(entidad: Entidad): Observable<any>{    
    return this.http.post<any>(this.host, entidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);     
      })
    );
  }

  updateEntidad(entidad: Entidad):Observable<any> {
    return this.http.put<any>(`${this.host}/${entidad.identidad}`,entidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al editar ', e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteEntidad(entidad: Entidad):Observable<any> {
    return this.http.put<any>(`${this.host}/${entidad.identidad}`, entidad).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Eliminar ', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
    
}

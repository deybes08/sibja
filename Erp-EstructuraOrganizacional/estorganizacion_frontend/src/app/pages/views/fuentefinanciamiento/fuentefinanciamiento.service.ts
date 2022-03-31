import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';

@Injectable({
  providedIn: 'root'
})
export class FuentefinanciamientoService {

  private host = `${environment.host_local}/api/fuenteFinanciamiento`;
  
  constructor(private http: HttpClient) { }

  getAllFuenteFinanciamiento(): Observable<FuenteFinanciamiento[]> {
    return this.http.get<FuenteFinanciamiento[]>(this.host);
  }

  getAllFuenteFinanciamientoPage(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];   
    /*************************************************************/
   return this.http.get(`${this.host}/page/${page}/${descripcion}`).pipe(
     tap((response: any) => {
       (response.content as FuenteFinanciamiento[]).forEach(fuenteFinanciamiento => {});
     }),
     map((response: any) => {
       (response.content as FuenteFinanciamiento[]).map(fuenteFinanciamiento => {
         return fuenteFinanciamiento;
       });
       return response;
     }),
     tap(response => {
       (response.content as FuenteFinanciamiento[]).forEach(fuenteFinanciamiento => {});
     })
   );
  }

  createFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<any> {
    return this.http.post<any>(this.host, fuenteFinanciamiento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<any> {
    return this.http.put<any>(`${this.host}/${fuenteFinanciamiento.idFuenteFinanciamiento}`, fuenteFinanciamiento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<any> {
    return this.http.delete<any>(`${this.host}/${fuenteFinanciamiento.idFuenteFinanciamiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllFuenteFinanciamientoActivos(): Observable<FuenteFinanciamiento[]> {
    return this.http.get<FuenteFinanciamiento[]>(`${this.host}/activos`);
  }

  getAllFuenteFinanciamientoVigentes(): Observable<FuenteFinanciamiento[]> {
    return this.http.get<FuenteFinanciamiento[]>(`${this.host}/vigentes`);
  }
}

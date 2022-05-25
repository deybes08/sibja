import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { DetallePaquete } from '../../../entities/detallePaquete';

@Injectable({
  providedIn: 'root'
})
export class DetallePaqueteService {

  private host = `${environment.host}/api/detallePaquete`;

  constructor(private http: HttpClient) { }

  getAllDetallePaquete(): Observable<DetallePaquete[]> {
    return this.http.get<DetallePaquete[]>(this.host);
  }

  //getAllDetallePaquetes(page: number, buscar: string): Observable<any> {
  //  return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
  //    tap((response: any) => {
  //      (response.content as DetallePaquete[]).forEach(detallePaquete => {});
  //    }),
  //    map((response: any) => {
  //      (response.content as DetallePaquete[]).map(detallePaquete => {
  //        return detallePaquete;
  //      });
  //      return response;
  //    }),
  //    tap(response => {
  //      (response.content as DetallePaquete[]).forEach(detallePaquete => {});
  //    })
  //  );
  //}

  createDetallePaquete(detallePaquete: DetallePaquete): Observable<any> {
    return this.http.post<any>(this.host, detallePaquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDetallePaquete(detallePaquete: DetallePaquete): Observable<any> {
    return this.http.put<any>(`${this.host}/${detallePaquete.idDetallePaquete}`, detallePaquete).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteDetallePaquete(detallePaquete: DetallePaquete): Observable<any> {
    return this.http.delete<any>(`${this.host}/${detallePaquete.idDetallePaquete}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

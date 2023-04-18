import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Titulo } from '../../../entities/titulo';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class TituloService {

  private host = `${environment.host}/api/titulo`;

  constructor(private http: HttpClient) { }

  getAllTitulos(): Observable<Titulo[]> {
    return this.http.get<Titulo[]>(this.host);
  }

  createTitulo(titulo: Titulo): Observable<any> {
    return this.http.post<any>(this.host, titulo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTitulo(titulo: Titulo): Observable<any> {
    return this.http.put<any>(`${this.host}/${titulo.idTitulo}`, titulo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTitulo(titulo: Titulo): Observable<any> {
    return this.http.delete<any>(`${this.host}/${titulo.idTitulo}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllTituloByTitulo(page: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/${page}/${buscar}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Titulo[]).forEach(titulo => {});
      }),
      map((response: any) => {
        (response.content as Titulo[]).map(titulo => {
          return titulo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Titulo[]).forEach(titulo => {});
      })
    );
  }

  subirRespaldo(archivo: File, idTitulo: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldo', archivo);
    formData.append('idTitulo', idTitulo.toString());
    const request = new HttpRequest('POST', `${this.host}/respaldo/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }
  obtenerTitulosDelFilepersonal(idPersona: number): Observable<Titulo[]> {
      return this.http.get<Titulo[]>(`${this.host}/filepersonal/${idPersona}`);
  }

  getReporteRespaldos(parametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/respaldos`, parametrosReporte, httpOptionsPDF);
  }
}

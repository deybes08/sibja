import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Curso } from '../../../entities/curso';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class CursoService {

  private host = `${environment.host}/api/curso`;

  constructor(private http: HttpClient) { }

  getAllCursos(): Observable<Curso[]> {
    return this.http.get<Curso[]>(this.host);
  }

  createCurso(curso: Curso): Observable<any> {
    return this.http.post<any>(this.host, curso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateCurso(curso: Curso): Observable<any> {
    return this.http.put<any>(`${this.host}/${curso.idCurso}`, curso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteCurso(curso: Curso): Observable<any> {
    return this.http.delete<any>(`${this.host}/${curso.idCurso}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllCursoByCurso(page: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/${page}/${buscar}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Curso[]).forEach(titulo => {});
      }),
      map((response: any) => {
        (response.content as Curso[]).map(titulo => {
          return titulo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Curso[]).forEach(titulo => {});
      })
    );
  }

  subirRespaldo(archivo: File, idCurso: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldo', archivo);
    formData.append('idCurso', idCurso.toString());
    const request = new HttpRequest('POST', `${this.host}/respaldo/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

  obtenerCursosDelFilepersonal(idPersona: number): Observable<Curso[]> {
      return this.http.get<Curso[]>(`${this.host}/filepersonal/${idPersona}`);
  }

  getReporteRespaldos(parametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/respaldos`, parametrosReporte, httpOptionsPDF);
  }
}

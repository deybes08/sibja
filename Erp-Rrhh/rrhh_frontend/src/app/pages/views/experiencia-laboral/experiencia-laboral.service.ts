import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {ExperienciaLaboral} from '../../../entities/ExperienciaLaboral';
import {catchError, map, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class ExperienciaLaboralService {

  private host = `${environment.host}/api/experiencia-laboral`;

  constructor(private http: HttpClient) { }

  index(): Observable<ExperienciaLaboral[]> {
    return this.http.get<ExperienciaLaboral[]>(`${this.host}`);
  }

  show(id: number): Observable<ExperienciaLaboral> {
    return this.http.get<ExperienciaLaboral>(`${this.host}/${id}`);
  }

  create(experienciaLaboral: ExperienciaLaboral): Observable<ExperienciaLaboral> {
    return this.http.post<ExperienciaLaboral>(`${this.host}`, experienciaLaboral);
  }

  update(id: number, experienciaLaboral: ExperienciaLaboral): Observable<ExperienciaLaboral> {
    return this.http.put<ExperienciaLaboral>(`${this.host}/${id}`, experienciaLaboral);
  }

  delete(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`);
  }

  buscarExperienciaLaboral(page: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/${page}/${buscar}/${idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as ExperienciaLaboral[]).forEach(experiencia => {});
      }),
      map((response: any) => {
        (response.content as ExperienciaLaboral[]).map(experiencia => {
          return experiencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as ExperienciaLaboral[]).forEach(experiencia => {});
      })
    );
  }

  subirRespaldo(archivo: File, idExperienciaLaboral: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldo', archivo);
    formData.append('idExperienciaLaboral', idExperienciaLaboral.toString());
    const request = new HttpRequest('PUT', `${this.host}/respaldo/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

  obtenerExperienciasDelFilepersonal(idPersona: number): Observable<ExperienciaLaboral[]> {
    return this.http.get<ExperienciaLaboral[]>(`${this.host}/filepersonal/${idPersona}`);
  }

  getReporteRespaldos(parametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/respaldos`, parametrosReporte, httpOptionsPDF);
  }

}

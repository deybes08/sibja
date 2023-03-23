import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import {Observable, throwError} from 'rxjs';
import {FilePersonal} from '../../../entities/filepersonal';
import {ParametrosReporteFilePersonal} from '../../../parametros/ParametrosReporteFilePersonal';
import {httpOptionsPDF} from '../../../config/constantes';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class FilePersonalService {

  private host = `${environment.host}/api/filepersonal`;
  constructor(private http: HttpClient) { }

  getFilePersonalUsuario(idUsuario: number): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(`${this.host}/${idUsuario}`);
  }

  getReporteFilePersonal(parametrosReporte: ParametrosReporteFilePersonal): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte`, parametrosReporte, httpOptionsPDF);
  }

  getFilePersonalByIdPersona(idPersona: number): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(`${this.host}/bypersona/${idPersona}`);
  }

  subirRespaldoPdf(archivo: File, idFilePersonal: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldoPdf', archivo);
    formData.append('idFilePersonal', idFilePersonal.toString());
    const request = new HttpRequest('PUT', `${this.host}/respaldo-pdf/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }
}

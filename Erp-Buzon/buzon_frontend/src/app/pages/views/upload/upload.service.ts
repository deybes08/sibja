import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import {environment} from '../../../../environments/environment';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class UploadService {

  private hostSubirArchivoBancaria = `${environment.host}/api/reclamobancaria`;
  private hostSubirArchivoSedem = `${environment.host}/api/reclamopuntosedem`;

  constructor(private http: HttpClient) {
  }

  subirArchivoBancaria(archivo: File, id, tipo: string): Observable<HttpEvent<{}>> {
    const formData = new FormData();
    formData.append('respaldo', archivo);
    formData.append('idReclamo', id);
    let req;
    if (tipo === 'BANCARIA') {
      req = new HttpRequest('PUT', `${this.hostSubirArchivoBancaria}/respaldo/`, formData, {
        reportProgress: true
      });
    } else {
      req = new HttpRequest('PUT', `${this.hostSubirArchivoSedem}/respaldo/`, formData, {
        reportProgress: true
      });
    }

    return this.http.request(req).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }
}

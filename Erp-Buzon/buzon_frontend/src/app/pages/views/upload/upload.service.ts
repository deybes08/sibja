import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import {environment} from '../../../../environments/environment';
import swall from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class UploadService {

  private host = `${environment.host_registrarSistema}/api/upload`;

  constructor(private http: HttpClient) {
  }

  subirFoto(archivo: File, id): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);
    formData.append('id', id);

    const req = new HttpRequest('POST', `${this.host}/imagen/`, formData, {
      reportProgress: true
    });

    return this.http.request(req);
  }

  subirPostulantesAdmitidos(archivo: File): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);

    const req = new HttpRequest('POST', `${this.host}/postulantesAdmitidos/`, formData, {
      reportProgress: true
    });

    return this.http.request(req);
  }
}

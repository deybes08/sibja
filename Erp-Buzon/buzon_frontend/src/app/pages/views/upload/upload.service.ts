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

  private hostSubirArchivoBancaria = `${environment.host}/api/reclamobancaria`;

  constructor(private http: HttpClient) {
  }

  subirArchivoBancaria(archivo: File, id): Observable<HttpEvent<{}>> {
    const formData = new FormData();
    formData.append('respaldo', archivo);
    formData.append('idReclamo', id.toString());

    const req = new HttpRequest('PUT', `${this.hostSubirArchivoBancaria}/respaldo/`, formData, {
      reportProgress: true
    });

    return this.http.request(req);
  }
}

import { HttpClient, HttpEvent, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class UploadService {

  private host=`${environment.host}/api`;

  constructor(private http: HttpClient) { }

  subirArchivoAmpliacion(respaldo:File, idPaqueteHabilitado, motivo:string, nuevaFechaLimite:string): Observable<HttpEvent<{}>> {
    const formData = new FormData();
    formData.append('respaldo', respaldo);
    formData.append('idPaqueteHabilitado', idPaqueteHabilitado);
    formData.append('motivo', motivo);
    formData.append('fechaLimite', nuevaFechaLimite);
    let req;
 
    req = new HttpRequest('PUT', `${this.host}/ampliacion/respaldo`, formData, {
      reportProgress: true
    });   

    return this.http.request(req).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

}

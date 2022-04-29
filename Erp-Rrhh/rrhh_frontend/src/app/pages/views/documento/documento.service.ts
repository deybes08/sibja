import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Documento } from '../../../entities/documento';
import { Requisito } from '../../../entities/requisito';

@Injectable({
  providedIn: 'root'
})
export class DocumentoService {

  private host = `${environment.host}/api/documento`;

  constructor(private http: HttpClient) { }

  getAllDocumento(): Observable<Documento[]> {
    return this.http.get<Documento[]>(this.host);
  }

  createDocumento(documento: Documento): Observable<any> {
    return this.http.post<any>(this.host, documento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDocumento(documento: Documento): Observable<any> {
    return this.http.put<any>(`${this.host}/${documento.idDocumento}`, documento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteDocumento(documento: Documento): Observable<any> {
    return this.http.delete<any>(`${this.host}/${documento.idDocumento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllRequisitosActivos(): Observable<Requisito[]> {
    return this.http.get<Requisito[]>(`${this.host}/requisito`);
  }

  getAllDocumentoByRequisito(requisito: Requisito): Observable<Documento[]> {
    return this.http.get<Documento[]>(`${this.host}/requisito/${requisito.idParametrica}`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { Medico } from '../../../entities/Medico';
import { catchError, map, tap } from 'rxjs/operators';
import { throwError } from 'rxjs';
import swal from 'sweetalert2';
import { DocumentoAsignacion } from '../../../entities/DocumentoAsignacion';

@Injectable({
  providedIn: 'root'
})
export class DocumentoAsignacionService {

  private host = `${environment.host}/api/documentoAsignacion`;

  constructor(private http: HttpClient) { }

  getAllDocumentoAsignacionByNroDocumentoAsignacion(page: number, medico: Medico, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/${page}/${medico.idpersona}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as DocumentoAsignacion[]).forEach(documentoAsignacion => {});
      }),
      map((response: any) => {
        (response.content as DocumentoAsignacion[]).map(documentoAsignacion => {
          return documentoAsignacion;
        });
        return response;
      }),
      tap(response => {
        (response.content as DocumentoAsignacion[]).forEach(documentoAsignacion => {});
      })
    );
  }

  createDocumentoAsignacion(documentoAsignacion: DocumentoAsignacion): Observable<any> {
    return this.http.post<any>(this.host, documentoAsignacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateDocumentacionAsignacion(documentoAsignacion: DocumentoAsignacion): Observable<any> {
    return this.http.put<any>(`${this.host}/${documentoAsignacion.idDocumentoAsignacion}`, documentoAsignacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  altaDocumentacionAsignacion(documentoAsignacion: DocumentoAsignacion): Observable<any> {
    return this.http.put<any>(`${this.host}/alta/${documentoAsignacion.idDocumentoAsignacion}`, documentoAsignacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDocumentoAsignacionActiva(medico: Medico): Observable<any> {
    return this.http.get<any>(`${this.host}/activo/${medico.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  finalizarAsignacion(documentoAsignacion: DocumentoAsignacion): Observable<any> {
    return this.http.put<any>(`${this.host}/finalizarAsignacion/${documentoAsignacion.idDocumentoAsignacion}`, documentoAsignacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

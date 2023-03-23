import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Documento } from '../../../entities/documento';
import { FilePersonal } from '../../../entities/filepersonal';
import { Gestion } from '../../../entities/gestion';
import { Requisito } from '../../../entities/requisito';
import { VerificacionRequisito } from '../../../entities/VerificacionRequisito';

@Injectable({
  providedIn: 'root'
})
export class DocumentoService {

  private host = `${environment.host}/api/documento`;
  private hostVerificacion =  `${environment.host}/api/verificacionRequisito`;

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

  getRequisitosPresentados(gestion: Gestion, filePersonal: FilePersonal, page: number): Observable<any> {

    return this.http.get<any>(`${this.hostVerificacion}/page/${page}/${filePersonal.idFilePersonal}/${gestion.idGestion}`).pipe(
      tap((response: any) => {
        (response.content as VerificacionRequisito[]).forEach(verificacionRequisito => {});
      }),
      map((response: any) => {
        (response.content as VerificacionRequisito[]).map(verificacionRequisito => {
          return verificacionRequisito;
        });
        return response;
      }),
      tap(response => {
        (response.content as VerificacionRequisito[]).forEach(verificacionRequisito => {});
      })
    );
  }

  createVerificacion(verificacionRequisito: VerificacionRequisito): Observable<any> {
    return this.http.post<any>(this.hostVerificacion, verificacionRequisito).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateVerificacion(verificacionRequisito: VerificacionRequisito): Observable<any> {
    return this.http.put<any>(`${this.hostVerificacion}/${verificacionRequisito.idVerificacionRequisito}`, verificacionRequisito).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getRequisitosAsignadoByGestionAndFilePersonal(gestion: Gestion, filePersonal: FilePersonal): Observable<VerificacionRequisito[]> {
    return this.http.get<VerificacionRequisito[]>(`${this.hostVerificacion}/${filePersonal.idFilePersonal}/${gestion.idGestion}`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { DocumentoAsignacion } from '../../../entities/DocumentoAsignacion';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class AsignacionCentroSaludService {

  private host = `${environment.host}/api/asignacionCentroSalud`;

  constructor(private http: HttpClient) { }

  getAllCentrosSaludAsignados(documentoAsignacion: DocumentoAsignacion): Observable<AsignacionCentroSalud[]> {
    return this.http.get<AsignacionCentroSalud[]>(`${this.host}/asignados/${documentoAsignacion.idDocumentoAsignacion}`);
  }

  createAsignacionCentroSalud(asignacionCentroSalud: AsignacionCentroSalud): Observable<any> {
    return this.http.post<any>(this.host, asignacionCentroSalud).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionCentroSalud(asignacionCentroSalud: AsignacionCentroSalud):Observable<any>{
    return this.http.put<any>(`${this.host}/${asignacionCentroSalud.idAsignacionCentrosalud}`, asignacionCentroSalud).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }
}

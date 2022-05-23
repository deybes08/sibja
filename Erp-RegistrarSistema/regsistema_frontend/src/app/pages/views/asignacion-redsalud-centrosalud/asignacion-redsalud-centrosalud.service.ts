import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { AsignacionRedsaludCentrosalud } from '../../../entities/AsignacionRedsaludCentrosalud';
import { CentroSalud } from '../../../entities/centro-salud';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class AsignacionRedsaludCentrosaludService {

  private host=`${environment.host}/api/asignacionRedsaludCentrosalud`;

  constructor(private http: HttpClient) { }

  getAllRedesAsignadosCentroSalud(centroSalud: CentroSalud): Observable<AsignacionRedsaludCentrosalud[]> {
    return this.http.get<AsignacionRedsaludCentrosalud[]>(`${this.host}/${centroSalud.idCentroSalud}`);
  }

  getRegistroActivoByCentroSalud(centroSalud: CentroSalud): Observable<AsignacionRedsaludCentrosalud> {
    return this.http.get<AsignacionRedsaludCentrosalud>(`${this.host}/existe/${centroSalud.idCentroSalud}`);
  }

  createAsignacionRedsaludCentrosalud(asignacion: AsignacionRedsaludCentrosalud):Observable<any>{
    return this.http.post<any>(`${this.host}`, asignacion).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionRedsaludCentrosalud(asignacion: AsignacionRedsaludCentrosalud):Observable<any>{
    return this.http.put<any>(`${this.host}/${asignacion.idAsignacionRedsaludCentrosalud}`, asignacion).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

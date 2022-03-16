import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { host } from '../../../config/constantes';
import { AsignacionRedSaludCentroSalud } from '../../../entities/AsignacionRedSaludCentroSalud';
import { CentroSalud } from '../../../entities/centro-salud';
import { RedSalud } from '../../../entities/red-salud';
import swal from 'sweetalert2';
@Injectable({
  providedIn: 'root'
})
export class AsignacionRedsaludCentrosaludService {

  private host=`${host}/api/asignar_redsalud_centrosalud`;

  constructor(private http: HttpClient) { }

  getAllCentroSaludAsignadosPorRedSalud(redSalud: RedSalud): Observable<AsignacionRedSaludCentroSalud[]> {
    return this.http.get<AsignacionRedSaludCentroSalud[]>(`${this.host}/asignados/${redSalud.idRedSalud}`);
  }

  getAsignacionSiExiste(centroSalud: CentroSalud, redSalud: RedSalud): Observable<AsignacionRedSaludCentroSalud> {
    return this.http.get<AsignacionRedSaludCentroSalud>(`${this.host}/existe/${centroSalud.idCentroSalud}/${redSalud.idRedSalud}`);
  }

  createAsignacionCentroSaludRedSalud(asignacionCentrosaludRedsalud: AsignacionRedSaludCentroSalud):Observable<any>{
    return this.http.post<any>(`${this.host}`, asignacionCentrosaludRedsalud).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionCentroSaludRedSalud(asignacionCentrosaludRedsalud: AsignacionRedSaludCentroSalud):Observable<any>{
    return this.http.put<any>(`${this.host}/${asignacionCentrosaludRedsalud.idAsignacionRedsaludCentrosalud}`, asignacionCentrosaludRedsalud).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

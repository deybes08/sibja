import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { AsignacionRedsaludMunicipio } from '../../../entities/AsignacionRedsaludMunicipio';
import { RedSalud } from '../../../entities/red-salud';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class AsignacionRedsaludMunicipioService {

  private host=`${environment.host}/api/asignacionRedsaludMunicipio`;

  constructor(private http: HttpClient) { }

  getMunicipiosAsignados(redSalud: RedSalud): Observable<AsignacionRedsaludMunicipio[]> {
    return this.http.get<AsignacionRedsaludMunicipio[]>(`${this.host}/${redSalud.idRedSalud}`);
  }

  createAsignacionRedsaludMunicipio(asignacion: AsignacionRedsaludMunicipio):Observable<any>{
    return this.http.post<any>(`${this.host}`, asignacion).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionRedsaludMunicipio(asignacion: AsignacionRedsaludMunicipio):Observable<any>{
    return this.http.put<any>(`${this.host}/${asignacion.idAsignacionRedsaludMunicipio}`, asignacion).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

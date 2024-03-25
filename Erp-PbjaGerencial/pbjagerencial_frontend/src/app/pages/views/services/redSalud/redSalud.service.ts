import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { RedSalud } from '../../../../entities/redSalud';

import { Departamento as DepartamentoSibja } from '../../../../entities/sibja/departamento';
import { RedSalud as RedSaludSibja } from './../../../../entities/sibja/red-salud';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
@Injectable({
  providedIn: 'root'
})
export class RedSaludService {

private host = `${environment.host}/api/redSalud`;
private hostRedSaludSibja=`${environment.host_registrarSistema}/api/redSalud`;
  
constructor(private http: HttpClient) { }

  getAllRedSaluds(codigoDepartamento): Observable<RedSalud[]> {
      return this.http.get<RedSalud[]>(`${this.host}/${codigoDepartamento}`);
  }

  getAllHealthRedAssignedDepartamento(departamento: DepartamentoSibja): Observable<RedSaludSibja[]> {
    return this.http.get<RedSaludSibja[]>(`${this.hostRedSaludSibja}/healthRedAssignedDepartamento/${departamento.idDepartamento}`);
  }

  getAllHealthNetworkAssignedByCodeMunicipality(codeMunicipality: string[]): Observable<RedSaludSibja[]> {
    return this.http.post<RedSaludSibja[]>(`${this.hostRedSaludSibja}/healthNetworkAssignedByCodeMunicipality`,codeMunicipality).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener Datos de la Base de datos',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

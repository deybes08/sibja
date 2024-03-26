import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Municipio } from '../../../../entities/municipio';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { Provincia as ProvinciaSibja } from '../../../../entities/sibja/provincia';
import { Municipio as MunicipioSibja } from './../../../../entities/sibja/municipio';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host = `${environment.host}/api/municipio`;
  private hostMunicipioSibja=`${environment.host_registrarSistema}/api/municipio`;
  
  constructor(private http: HttpClient) { }

  getAllMunicipios(idprovincia:number): Observable<Municipio[]> {
    if(idprovincia.toString() !== 'undefined')
    return this.http.get<Municipio[]>(`${this.host}/${idprovincia}`);
  }

  getAllMunicipiosActivos(provincia: ProvinciaSibja): Observable<MunicipioSibja[]> {
    return this.http.get<MunicipioSibja[]>(`${this.hostMunicipioSibja}/activos/${provincia.idProvincia}`);
  }

  getMunicipioXDepartamento(iddepartamento: number): Observable<any> {
    return this.http.get<any>(`${this.hostMunicipioSibja}/departamento/${iddepartamento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllMunicipalityAssignedByCodeDepartamento(codeDepartment: string[]): Observable<MunicipioSibja[]> {
    return this.http.post<MunicipioSibja[]>(`${this.hostMunicipioSibja}/municipalityAssignedByCodeDepartamento`,codeDepartment).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        Swal.fire('Error al Obtener Datos de la Base de datos',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

}

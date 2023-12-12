import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { Municipio } from './../../../../entities/municipio';
import { Provincia } from './../../../../entities/provincia';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host=`${environment.host_registrarSistema}/api/municipio`;

  constructor(private http: HttpClient) { }

  getAllMunicipiosActivosBolivia(): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/activos`);
  }

  getAllMunicipiosActivos(provincia: Provincia): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/activos/${provincia.idProvincia}`);
  }

  getMunicipioPorCodigo(codigoMunicipio: string): Observable<any> {
    return this.http.get<any>(`${this.host}/codigo/${codigoMunicipio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getMunicipioXDepartamento(iddepartamento: number): Observable<any> {
    return this.http.get<any>(`${this.host}/departamento/${iddepartamento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllMunicipiosAsignados(): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/asignados/medico`);
  }

  getAllMunicipiosByDepatamento(idDepatamento: number): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/reporte/${idDepatamento}`);
  }
}

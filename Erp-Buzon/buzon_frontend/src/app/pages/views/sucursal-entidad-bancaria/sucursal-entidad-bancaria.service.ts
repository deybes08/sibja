import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { SucursalEntidadBancaria } from '../../../entities/SucursalEntidadBancaria';

@Injectable({
  providedIn: 'root'
})
export class SucursalEntidadBancariaService {

  private host = `${environment.host}/api/sucursalentidadbancaria`
  constructor(private http: HttpClient) { }

  getEntidadBancariaPorMunicipio(idMunicipio: number): Observable<any> {
    return this.http.get<any>(`${this.host}/buscar/municipio/${idMunicipio}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  buscarSucursal (idDepartamento: number, idEntidadBancaria: number): Observable<SucursalEntidadBancaria[]> {
    return this.http.get<SucursalEntidadBancaria[]>(`${this.host}/buscar/${idDepartamento}/${idEntidadBancaria}`);
  }

}

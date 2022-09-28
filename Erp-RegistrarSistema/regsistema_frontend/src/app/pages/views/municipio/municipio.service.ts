import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Municipio } from '../../../entities/municipio';
import { Provincia } from '../../../entities/provincia';
import { RedSalud } from '../../../entities/red-salud';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host=`${environment.host}/api/municipio`;

  constructor(private http: HttpClient) { }

  getByDescripcionAndProvincia(page: number, parametrosBusqueda: object): Observable<any> {

    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    let idProvincia = parametrosBusqueda["idProvincia"];
    /*************************************************************/

    if( descripcion == undefined ){
      descripcion = '*';
    }
    
    return this.http.get(`${this.host}/page/${page}/${descripcion}/${idProvincia}`).pipe(
      tap((response: any) => {
        (response.content as Municipio[]).forEach(municipio => {});
      }),
      map((response: any) => {
        (response.content as Municipio[]).map(provincia => {
          return provincia;
        });
        return response;
      }),
      tap(response => {
        (response.content as Municipio[]).forEach(municipio => {});
      })
    );
  }

  createMunicipio(municipio: Municipio):Observable<any>{
    return this.http.post<any>(`${this.host}`, municipio).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateMunicipio(municipio: Municipio):Observable<any>{
    return this.http.put<any>(`${this.host}/${municipio.idMunicipio}`, municipio).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteMunicipio(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getAllMunicipiosActivos(provincia: Provincia): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/activos/${provincia.idProvincia}`);
  }

  getAllMunicipiosLibres(provincia: Provincia, redSalud: RedSalud): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/libres/${provincia.idProvincia}/${redSalud.idRedSalud}`);
  }
}

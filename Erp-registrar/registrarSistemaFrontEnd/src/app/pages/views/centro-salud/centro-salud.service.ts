import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { host } from '../../../config/constantes';
import { CentroSalud } from '../../../entities/centro-salud';
import swal from 'sweetalert2';
import { Municipio } from '../../../entities/municipio';

@Injectable({
  providedIn: 'root'
})
export class CentroSaludService {

  private host=`${host}/api/centroSalud`;

  constructor(private http: HttpClient) { }

  getByDescripcionAndMunicipio(page: number, parametrosBusqueda: object): Observable<any> {

    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    let idMunicipio = parametrosBusqueda["idMunicipio"];
    /*************************************************************/

    if( descripcion == undefined ){
      descripcion = '*';
    }
    
    return this.http.get(`${this.host}/page/${page}/${descripcion}/${idMunicipio}`).pipe(
      tap((response: any) => {
        (response.content as CentroSalud[]).forEach(centroSalud => {});
      }),
      map((response: any) => {
        (response.content as CentroSalud[]).map(centroSalud => {
          return centroSalud;
        });
        return response;
      }),
      tap(response => {
        (response.content as CentroSalud[]).forEach(centroSalud => {});
      })
    );
  }

  getByDescripcionAndRedSalud(page: number, parametrosBusqueda: object): Observable<any> {

    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    let idRedSalud = parametrosBusqueda["idRedSalud"];
    /*************************************************************/

    if( descripcion == undefined ){
      descripcion = '*';
    }
    
    return this.http.get(`${this.host}/red_salud/page/${page}/${descripcion}/${idRedSalud}`).pipe(
      tap((response: any) => {
        (response.content as CentroSalud[]).forEach(centroSalud => {});
      }),
      map((response: any) => {
        (response.content as CentroSalud[]).map(centroSalud => {
          return centroSalud;
        });
        return response;
      }),
      tap(response => {
        (response.content as CentroSalud[]).forEach(centroSalud => {});
      })
    );
  }

  createCentroSalud(centroSalud: CentroSalud):Observable<any>{
    return this.http.post<any>(`${this.host}`, centroSalud).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateCentroSalud(centroSalud: CentroSalud):Observable<any>{
    return this.http.put<any>(`${this.host}/${centroSalud.idCentroSalud}`, centroSalud).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteCentroSalud(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getCentrosSaludAsignadosRedSalud(page: number, parametrosBusqueda: object): Observable<any> {

    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    let idRedSalud = parametrosBusqueda["idRedSalud"];
    /*************************************************************/

    if( descripcion == undefined ){
      descripcion = '*';
    }
    
    return this.http.get(`${this.host}/asignadosByRed/page/${page}/${descripcion}/${idRedSalud}`).pipe(
      tap((response: any) => {
        (response.content as CentroSalud[]).forEach(centroSalud => {});
      }),
      map((response: any) => {
        (response.content as CentroSalud[]).map(centroSalud => {
          return centroSalud;
        });
        return response;
      }),
      tap(response => {
        (response.content as CentroSalud[]).forEach(centroSalud => {});
      })
    );
  }

  getAllCentroSaludDisponiblesPorMunicipio(municipio: Municipio): Observable<CentroSalud[]> {
    return this.http.get<CentroSalud[]>(`${this.host}/centrosSaludDisponible/${municipio.idMunicipio}`);
  }
}

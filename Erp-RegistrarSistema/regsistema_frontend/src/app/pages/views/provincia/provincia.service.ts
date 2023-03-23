import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Departamento } from '../../../entities/deparatmento';
import { Provincia } from '../../../entities/provincia';

@Injectable({
  providedIn: 'root'
})
export class ProvinciaService {
  
  private host=`${environment.host}/api/provincia`;

  constructor(private http: HttpClient) { }

  getAllProvincias(): Observable<Provincia[]> {
    return this.http.get<Provincia[]>(this.host);
  }

  createProvincia(provincia: Provincia):Observable<any>{
    return this.http.post<any>(`${this.host}`, provincia).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateProvincia(provincia: Provincia):Observable<any>{
    return this.http.put<any>(`${this.host}/${provincia.idProvincia}`, provincia).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteProvincia(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getByDescripcionAndDepartamento(page: number, parametrosBusqueda: object): Observable<any> {

    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    let idDepartamento = parametrosBusqueda["idDepartamento"];
    /*************************************************************/

    if( descripcion == undefined ){
      descripcion = '*';
    }
    
    return this.http.get(`${this.host}/page/${page}/${descripcion}/${idDepartamento}`).pipe(
      tap((response: any) => {
        (response.content as Provincia[]).forEach(provincia => {});
      }),
      map((response: any) => {
        (response.content as Provincia[]).map(provincia => {
          return provincia;
        });
        return response;
      }),
      tap(response => {
        (response.content as Provincia[]).forEach(provincia => {});
      })
    );
  }

  getAllProvinciasActivos(departamento: Departamento): Observable<Provincia[]> {
    return this.http.get<Provincia[]>(`${this.host}/activos/${departamento.idDepartamento}`);
  }
}

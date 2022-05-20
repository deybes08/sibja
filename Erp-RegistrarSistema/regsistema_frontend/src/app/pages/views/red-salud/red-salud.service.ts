import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { CentroSalud } from '../../../entities/centro-salud';
import { Departamento } from '../../../entities/deparatmento';
import { RedSalud } from '../../../entities/red-salud';

@Injectable({
  providedIn: 'root'
})
export class RedSaludService {

  private host=`${environment.host}/api/redSalud`;
  
  constructor(private http: HttpClient) { }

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
        (response.content as RedSalud[]).forEach(redSalud => {});
      }),
      map((response: any) => {
        (response.content as RedSalud[]).map(redSalud => {
          return redSalud;
        });
        return response;
      }),
      tap(response => {
        (response.content as RedSalud[]).forEach(RedSalud => {});
      })
    );
  }

  createRedSalud(redSalud: RedSalud):Observable<any>{
    return this.http.post<any>(`${this.host}`, redSalud).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateRedSalud(redSalud: RedSalud):Observable<any>{
    return this.http.put<any>(`${this.host}/${redSalud.idRedSalud}`, redSalud).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteRedSalud(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getAllRedesSaludActivosByDepartamento(departamento: Departamento): Observable<RedSalud[]> {
    return this.http.get<RedSalud[]>(`${this.host}/activos/${departamento.idDepartamento}`);
  }

  getAllRedesSaludNoAsignados(departamento: Departamento, centroSalud: CentroSalud): Observable<RedSalud[]> {
    return this.http.get<RedSalud[]>(`${this.host}/noAsignados/${departamento.idDepartamento}/${centroSalud.idCentroSalud}`);
  }
}

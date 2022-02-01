import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { map, tap } from 'rxjs/operators';
import { catchError } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { Proceso } from '../../../entities/proceso';

@Injectable({
  providedIn: 'root'
})
export class ProcesoService {

  private host=`${host_local}/api/proceso`;

  constructor(private http: HttpClient) { }

  getAllProceso():Observable<Proceso[]>{
    return this.http.get<Proceso[]>(`${this.host}`);
  }

  getProceso(idProceso: number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idProceso}`);  
  }

  createProceso(proceso: Proceso):Observable<any>{
    return this.http.post<any>(this.host, proceso).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateProceso(proceso: Proceso):Observable<any>{
    return this.http.put<any>(`${this.host}/${proceso.idProceso}`, proceso).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deleteProceso(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  getAllCursoByCurso(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let proceso = parametrosBusqueda["proceso"];
    /*************************************************************/
    return this.http.get(`${this.host}/${page}/${proceso}`).pipe(
      tap((response: any) => {
        (response.content as Proceso[]).forEach(proceso => {});
      }),
      map((response: any) => {
        (response.content as Proceso[]).map(proceso => {
          return proceso;
        });
        return response;
      }),
      tap(response => {
        (response.content as Proceso[]).forEach(proceso => {});
      })
    );
  }
}

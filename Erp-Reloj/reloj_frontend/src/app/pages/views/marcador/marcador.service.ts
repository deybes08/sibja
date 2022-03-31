import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { MarcadorBiometrico } from '../../../entities/marcadorbiometrico';

@Injectable({
  providedIn: 'root'
})

export class MarcadorService {
  
  private host_appReloj=`${environment.host_appReloj}/api/marcadorbiometrico`;
  
  constructor(private http: HttpClient) { }

  getAllMarcador(): Observable<any> {
    return this.http.get<MarcadorBiometrico[]>(this.host_appReloj);
  }

  getMarcador(page: number, parametrosBusqueda: object):Observable<any>{
    /***************extraer variables del objeto******************/
    let nombre = parametrosBusqueda["nombre"];
    let ruta = "";

    if(nombre == "*" || nombre == undefined || nombre == ""){
      ruta = this.host_appReloj + "/page/" + page; 
    }else{
      ruta = this.host_appReloj + "/" + page + "/" + nombre; 
    }
    
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as MarcadorBiometrico[]).forEach(marcador => {});
      }),
      map((response: any) => {
        (response.content as MarcadorBiometrico[]).map(marcador => {
          return marcador;
        });
        return response;
      }),
      tap(response => {
        (response.content as MarcadorBiometrico[]).forEach(marcador => {});
      })
    );
  }

  getMarcadorByPiso(page: number, parametrosBusqueda: object):Observable<any>{
    /***************extraer variables del objeto******************/
    let idpiso = parametrosBusqueda["objetoPiso"].idPiso;
    let ruta = this.host_appReloj + "/page/" + page + "/piso/" + idpiso; 
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as MarcadorBiometrico[]).forEach(marcador => {});
      }),
      map((response: any) => {
        (response.content as MarcadorBiometrico[]).map(marcador => {
          return marcador;
        });
        return response;
      }),
      tap(response => {
        (response.content as MarcadorBiometrico[]).forEach(marcador => {});
      })
    );
  }

  deleteMarcador(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host_appReloj}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  createMarcador(marcador:MarcadorBiometrico):Observable<any>{
    return this.http.post<any>(this.host_appReloj, marcador).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateMarcador(marcador:MarcadorBiometrico):Observable<any>{
    return this.http.put<any>(`${this.host_appReloj}/${marcador.idmarcador}`, marcador).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }
}
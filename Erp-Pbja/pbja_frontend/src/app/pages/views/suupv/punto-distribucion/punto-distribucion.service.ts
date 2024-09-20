import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { Municipio } from '../../../../entities/municipio';
import { PuntoDistribucionSedem } from '../../../../entities/suppv/puntoDistribucionSedem';
import { TipoPuntoDistribucion } from '../../../../entities/suppv/tipo-punto-distribucion';
import { Departamento } from '../../../../entities/departamento';

@Injectable({
  providedIn: 'root'
})
export class PuntoDistribucionService {

  private host=`${environment.host}/api/puntoDistribucionSedem`;
  private host2 = `${environment.host}/api`;

  constructor(private http: HttpClient) { }

  getAllPuntoDistribucion(): Observable<TipoPuntoDistribucion[]> {
    return this.http.get<TipoPuntoDistribucion[]>(this.host);
  }

  getPuntoDistribucionByMunicipio(page: number, municipio: Municipio): Observable<any> {
    
    return this.http.get(`${this.host}/page/${page}/${municipio.idMunicipio}`).pipe(
      tap((response: any) => {
        (response.content as PuntoDistribucionSedem[]).forEach(puntosDistribucion => {});
      }),
      map((response: any) => {
        (response.content as PuntoDistribucionSedem[]).map(puntosDistribucion => {
          return puntosDistribucion;
        });
        return response;
      }),
      tap(response => {
        (response.content as PuntoDistribucionSedem[]).forEach(PuntoDistribucionSedem => {});
      })
    );
  }

  createPuntoDistribucion(puntoDistribucion: PuntoDistribucionSedem):Observable<any>{
    return this.http.post<any>(this.host, puntoDistribucion).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updatePuntoDistribucion(puntoDistribucion: PuntoDistribucionSedem):Observable<any>{
    return this.http.put<any>(`${this.host}/${puntoDistribucion.idPuntoDistribucionSedem}`, puntoDistribucion).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updatePuntoDistribucionPorCodigo(puntoDistribucion: PuntoDistribucionSedem):Observable<any>{
    return this.http.put<any>(`${this.host}/${puntoDistribucion.codigoPuntoDistribucion}`, puntoDistribucion).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  getPuntoDistribucion(codigoPuntoDistribucion: string): Observable<any> {
    return this.http.get<any>(`${this.host}/codigoPuntoDistribucion/${codigoPuntoDistribucion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  getAllPuntosDistribucion(): Observable<PuntoDistribucionSedem[]> {
    return this.http.get<PuntoDistribucionSedem[]>(this.host);
  }
  
  getAllPuntoSedemDistribucion(departamento: Departamento): Observable<PuntoDistribucionSedem[]> {
  
  return this.http.get<PuntoDistribucionSedem[]>(`${this.host2}/puntoDistribucionSedem/puntoSedem/${departamento.idDepartamento}`);
  }


}

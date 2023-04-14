import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { TipoDocumento } from '../../../entities/tipodocumento';

@Injectable({
  providedIn: 'root'
})
export class TipodocumentoService {

  private host=`${host_local}/api/tipoDocumento`;

  constructor(private http: HttpClient) { }

  getAllTipoDocumento():Observable<TipoDocumento[]>{
    return this.http.get<TipoDocumento[]>(`${this.host}`);
  }

  getTipoDocumento(idTipoDocumento: number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idTipoDocumento}`);  
  }

  createTipoDocumento(tipoDocumento: TipoDocumento):Observable<any>{
    return this.http.post<any>(this.host, tipoDocumento).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateTipoDocumento(tipoDocumento: TipoDocumento):Observable<any>{
    return this.http.put<any>(`${this.host}/${tipoDocumento.idTipoDocumento}`, tipoDocumento).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deleteTipoDocumento(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  getAllTipoDocumentoByTipo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let tipo = parametrosBusqueda["tipo"];
    /*************************************************************/
    return this.http.get(`${this.host}/${page}/${tipo}`).pipe(
      tap((response: any) => {
        (response.content as TipoDocumento[]).forEach(tipoDocumento => {});
      }),
      map((response: any) => {
        (response.content as TipoDocumento[]).map(tipoDocumento => {
          return tipoDocumento;
        });
        return response;
      }),
      tap(response => {
        (response.content as TipoDocumento[]).forEach(TipoDocumento => {});
      })
    );
  }
}

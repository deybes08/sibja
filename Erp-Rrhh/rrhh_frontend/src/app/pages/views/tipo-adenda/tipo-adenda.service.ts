import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { throwError } from 'rxjs';
import { Observable } from 'rxjs-compat';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { TipoAdenda } from '../../../entities/TipoAdenda';

@Injectable({
  providedIn: 'root'
})
export class TipoAdendaService {

  private host=`${environment.host}/api/tipoAdenda`;

  constructor(private http: HttpClient) { }

  getAllTipoAdendas():Observable<TipoAdenda[]>{
    return this.http.get<TipoAdenda[]>(`${this.host}`) 
  }

  getAllTipoAdendaActivos():Observable<TipoAdenda[]>{
    return this.http.get<TipoAdenda[]>(`${this.host}/activos`) 
  } 

  getTipoAdenda(idParametrica: number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idParametrica}`);  
  }

  createTipoAdenda(tipoAdenda: TipoAdenda):Observable<any>{
    return this.http.post<any>(this.host, tipoAdenda).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateTipoAdenda(tipoAdenda: TipoAdenda):Observable<any>{
    return this.http.put<any>(`${this.host}/${tipoAdenda.idParametrica}`, tipoAdenda).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deleteTipoAdenda(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }
}

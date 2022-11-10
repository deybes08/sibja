import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Infraestructura } from '../../../entities/infraestructura';

@Injectable({
  providedIn: 'root'
})
export class InfraestructuraService {

  private host=`${environment.host}/api/infraestructura`;

  constructor(private http: HttpClient) { }

  getAllInfraestructura():Observable<Infraestructura[]>{
    return this.http.get<Infraestructura[]>(`${this.host}`) 
  }

  getAllInfraestructuraMedicos():Observable<Infraestructura[]>{
    return this.http.get<Infraestructura[]>(`${this.host}/medicos`) 
  }

  getAllInfraestructuraActivos():Observable<Infraestructura[]>{
    return this.http.get<Infraestructura[]>(`${this.host}/activos`) 
  }

  getAllInfraestructuraByUsuario(idusuario:number):Observable<Infraestructura[]>{
    return this.http.get<Infraestructura[]>(`${this.host}/usuario/${idusuario}`)
  }

  getInfraestructura(idinfraestructura:number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idinfraestructura}`);  
  }

  createInfraestructura(infraestructura:Infraestructura):Observable<any>{
    return this.http.post<any>(this.host, infraestructura).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateInfraestructura(infraestructura:Infraestructura):Observable<any>{
    return this.http.put<any>(`${this.host}/${infraestructura.idInfraestructura}`, infraestructura).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deleteInfraestructura(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

}

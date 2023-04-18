import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Infraestructura } from '../../../entities/infraestructura';
import { Piso } from '../../../entities/piso';

@Injectable({
  providedIn: 'root'
})
export class PisoService {

  private host=`${environment.host}/api/piso`;

  constructor(private http: HttpClient) { }

  getAllPisos():Observable<Piso[]>{
    return this.http.get<Piso[]>(`${this.host}`);
  }

  getAllPiso(infraestructura:Infraestructura):Observable<Piso[]>{
    return this.http.get<Piso[]>(`${this.host}/infraestructura/${infraestructura.idInfraestructura}`);
  }

 
  getAllPisoByUsuario(idusuario:number):Observable<Piso[]>{
    return this.http.get<Piso[]>(`${this.host}/usuario/${idusuario}`)
  }

  getPiso(idpiso:number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idpiso}`);  
  }

  createPiso(piso:Piso):Observable<any>{
    return this.http.post<any>(this.host, piso).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updatePiso(piso:Piso):Observable<any>{
    return this.http.put<any>(`${this.host}/${piso.idPiso}`, piso).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deletePiso(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

}

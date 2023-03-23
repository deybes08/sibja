import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { UsuarioDepartamento } from '../../../entities/usuarioDepartamento';

@Injectable({
  providedIn: 'root'
})
export class UsuarioDepartamentoService {

  private host=`${environment.host}/api/usuarioDepartamento`;

  constructor(private http: HttpClient) { }

  createUsuarioDepartamento(usuarioDepartamento: UsuarioDepartamento):Observable<any>{
    return this.http.post<any>(this.host, usuarioDepartamento).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateUsuarioDepartamento(usuarioDepartamento: UsuarioDepartamento):Observable<any>{
    return this.http.put<any>(`${this.host}/${usuarioDepartamento.idUsuarioDepartamento}`, usuarioDepartamento).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  deleteUsuarioDepartamento(id: number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  getDepartamentosAsignados(idusuario: number): Observable<UsuarioDepartamento[]> {
    return this.http.get<UsuarioDepartamento[]>(`${this.host}/asignados/${idusuario}`);
  }

  getUsuarioDepartamentoBaseTrabajoTrue(idUsuario: number): Observable<UsuarioDepartamento> {
    return this.http.get<UsuarioDepartamento>(`${this.host}/activo/${idUsuario}`);
  }
}

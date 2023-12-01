import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swall from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Usuario } from '../../../entities/usuario';
import { Persona } from '../../../entities/persona';

@Injectable({
  providedIn: 'root'
})
export class UsuarioService {

  private host=`${environment.host_registrarSistema}/api/persona`;

  private hostDepartamento=`${environment.host_registrarSistema}/api/departamento`;

  private hostSuppv=`${environment.host}/api/departamento`;
  
  constructor(private http: HttpClient) { }


  getAllUsuario():Observable<Usuario[]>{
    return this.http.get<Usuario[]>(this.host);  
  }

  getAllTotalUsuarios():Observable<any>{
    return this.http.get<any>(`${this.host}/totalUsuarios`);  
  }

  getAllDepartamentosUsuario(idusuario: number):Observable<any>{
    return this.http.get<any>(`${this.hostDepartamento}/departamentosUsuario/${idusuario}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swall.fire('Error al obtener',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  createUsuario(persona:Persona):Observable<any>{
    return this.http.post<any>(`${this.host}`, persona).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swall.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateUsuario(usuario: Usuario):Observable<any>{
    return this.http.put<any>(`${this.host}/usuario/${usuario.idusuario}`, usuario).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swall.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteUsuario(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swall.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getUsuario(idusuario: number): Observable<Usuario> {
    return this.http.get<any>(`${this.host}/getusuario/${idusuario}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swall.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllDepartamentosUsuarioBase(): Observable<any> {
    return this.http.get<any>(`${this.hostSuppv}/departamentosUsuario`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swall.fire('Error al obtener', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

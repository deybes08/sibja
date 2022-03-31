import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Persona } from '../../../entities/persona';
import { Usuario } from '../../../entities/usuario';

@Injectable({
  providedIn: 'root'
})
export class PersonaService {

  private host = `${environment.host_registrarSistema}/api/persona`;

  constructor(private http: HttpClient) { }

  getAllPersona(): Observable<Persona[]> {
    return this.http.get<Persona[]>(this.host);
  }

  getBuscarPersona(buscarPersona: string): Observable<Persona[]> {
    return this.http.get<Persona[]>(`${this.host}/buscar/${buscarPersona}`);
  }

  getPersona(idpersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idpersona}`);
  }

  createPersona(persona: Persona): Observable<any> {
    return this.http.post<any>(`${this.host}`, persona).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePersona(persona: Persona): Observable<any> {
    return this.http.put<any>(`${this.host}/${persona.idpersona}`, persona).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deletePersona(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getUsuario(persona: Persona): Observable<Usuario> {
    return this.http.get<Usuario>(this.host + '/usuario/' + persona.idpersona).pipe(
      catchError(e => {
        console.error(e.error.mensaje);
        swal.fire('Error al consultar dato', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createUsuario(usuario: Usuario): Observable<any> {
    return this.http.post<any>(`${this.host}/usuario`, usuario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateUsuario(usuario: Usuario): Observable<any> {
    return this.http.put<any>(`${this.host}/usuario/${usuario.idusuario}`, usuario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

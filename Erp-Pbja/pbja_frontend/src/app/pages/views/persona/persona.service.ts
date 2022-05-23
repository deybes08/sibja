import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
<<<<<<< HEAD
<<<<<<< HEAD
//import { httpOptionsPDF } from '../../../config/constantes';
=======
>>>>>>> e0af6607b66b6b1e80659c69ebff28e21bcde48f
=======
>>>>>>> 0c39b99023c75cebee1f65edd8614bd136707d43
import { Persona } from '../../../entities/persona';
import { Usuario } from '../../../entities/usuario';
import { LoginService } from '../login/login.service';

@Injectable({
  providedIn: 'root'
})
export class PersonaService {

  private host = `${environment.host_registrarSistema}/api/persona`;
  private httpHeaders = new HttpHeaders({'Content-Type': 'application/json'});

  constructor(private http: HttpClient , private loginService: LoginService) { }

  getAllPersona(): Observable<Persona[]> {
    return this.http.get<Persona[]>(this.host);
  }

  getBuscarPersona(buscarPersona: string): Observable<Persona[]> {
    return this.http.get<Persona[]>(`${this.host}/buscar/${buscarPersona}`);
  }

  getPersona(idpersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idpersona}`);
  }

  getAllPersonas(page: number, nombre: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + nombre).pipe(
      tap((response: any) => {
        (response.content as Persona[]).forEach(persona => {});
      }),
      map((response: any) => {
        (response.content as Persona[]).map(persona => {
          return persona;
        });
        return response;
      }),
      tap(response => {
        (response.content as Persona[]).forEach(persona => {});
      })
    );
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

 /*creacion de usuarios*/

  createUsuario(usuario: Usuario): Observable<any> {
    return this.http.post<any>(`${this.host}/usuario`, usuario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateUsuarioPermiso(usuario: Usuario): Observable<any> {
    return this.http.put<any>(`${this.host}/usuariopermiso/${usuario.idusuario}`, usuario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateUsuarioActivo(usuario: Usuario): Observable<any> {
    return this.http.put<any>(`${this.host}/usuarioestado/${usuario.idusuario}`, usuario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
<<<<<<< HEAD
<<<<<<< HEAD

  // reporteRelojesBiometricos(tipo:string):Observable<any>{
  //   console.log(tipo);
  //   return this.http.get<any>(`${this.host}/Asistencia/${tipo}`,httpOptionsPDF ).pipe(
  //     catchError (e=> {
  //       console.log(e.error.message);
  //       swal.fire('Error al Obtener el reporte', e.error.mensaje, 'error');
  //       return throwError(e);
  //     } ))
  // }
=======
>>>>>>> e0af6607b66b6b1e80659c69ebff28e21bcde48f
=======
>>>>>>> 0c39b99023c75cebee1f65edd8614bd136707d43
}

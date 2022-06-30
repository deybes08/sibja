import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Persona } from '../../../entities/persona';

@Injectable({
  providedIn: 'root'
})
export class PersonaService {

  private host = `${environment.host}/api/persona`;
  private hostBja = `${environment.host}/api/personaBja`;

  constructor(private http: HttpClient) { }

  getBuscarPersonaBja(): Observable<Persona[]> {
    return this.http.get<Persona[]>(this.hostBja);
  }

  getAllPersona(): Observable<Persona[]> {
    return this.http.get<Persona[]>(this.host);
  }

  createPersona(persona: Persona): Observable<any> {
    return this.http.post<any>(this.host, persona).pipe(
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

  deletePersona(persona: Persona): Observable<any> {
    return this.http.delete<any>(`${this.host}/${persona.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getBuscarPersonaPorParametros(documento: string, nacimiento: string, complemento: string): Observable<Persona[]> {
    return this.http.get<Persona[]>(`${this.host}/busca/${documento}/${nacimiento}/${complemento}`);
  }
}

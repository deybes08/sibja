import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { Persona } from '../../../../entities/persona';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PersonaService {

  private host = `${environment.host_registrarSistema}/api/persona`;

  constructor(private http: HttpClient) { }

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

  buscarPersonaAutorizada(buscarBeneficiario: any): Observable<any> {
    console.log(buscarBeneficiario.fechaNacimiento);
    let documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != undefined) {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.host}/buscarPersonaAutorizada/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

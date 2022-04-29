import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { NivelOrganizacional } from '../../../entities/nivelorganizacional';

@Injectable({
    providedIn: 'root'
  })
  export class NivelOrganizacionalService{
    private host = `${environment.host_local}/api/nivelorganizacional`;
    
    constructor(private http: HttpClient) { }

    getAllNivelOrganizacional(): Observable<NivelOrganizacional[]> {
        return this.http.get<NivelOrganizacional[]>(this.host);
    }

    getAllNivelOrganizacionalPage(page: number, descripcion: string): Observable<any> {
        return this.http.get(this.host + '/page/' + page  + '/' + descripcion).pipe(
          tap((response: any) => {
            (response.content as NivelOrganizacional[]).forEach(nivelOrganizacional => {});
          }),
          map((response: any) => {
            (response.content as NivelOrganizacional[]).map(nivelOrganizacional => {
              return nivelOrganizacional;
            });
            return response;
          }),
          tap(response => {
            (response.content as NivelOrganizacional[]).forEach(nivelOrganizacional => {});
          })
        );
      }

    createUnidadOrganizacional(nivelOrganizacional: NivelOrganizacional): Observable<any>{         
        return this.http.post<any>(this.host, nivelOrganizacional).pipe(
            catchError(e => {
                console.log(e.error.mensaje);
                Swal.fire('Error al Crear', e.error.mensaje, 'error');
                return throwError(e);     
            })
        );
    }   
    
    updateUnidadOrganizacional(nivelOrganizacional: NivelOrganizacional):Observable<any> {
        return this.http.put<any>(`${this.host}/${nivelOrganizacional.idnivelorganizacional}`,nivelOrganizacional).pipe(
          catchError(e => {
            console.log(e.error.mensaje);
            Swal.fire('Error al editar ', e.error.mensaje,'error');
            return throwError(e);
          })
        );
    }

}
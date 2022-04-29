import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';

@Injectable({
    providedIn: 'root'
  })
  export class UnidadOrganizacionalService{
    private host = `${environment.host_local}/api/uo`;
    
    constructor(private http: HttpClient) { }

    getAllUnidadOrganizacional(): Observable<UnidadOrganizacional[]> {
        return this.http.get<UnidadOrganizacional[]>(this.host);
    }

    getUnidadOrganizacional(iduo: number):Observable<any>{
        return this.http.get<any>(`${this.host}/${iduo}`);
    }

    getAllUnidadOrganizacionalPage(page: number, parametrosBusqueda: object): Observable<any> {
      /***************extraer variables del objeto******************/
      let descripcion = parametrosBusqueda["buscarVarios"];
      if(!descripcion){
        descripcion = "*";
      }
      let idda = parametrosBusqueda["objetoDireccionesAdministrativas"].idda;      
      /*************************************************************/
      return this.http.get(this.host + '/page/' + idda  + '/' + page  + '/' + descripcion).pipe(
        tap((response: any) => {
          (response.content as UnidadOrganizacional[]).forEach(unidadOrganizacional => {});
        }),
        map((response: any) => {
          (response.content as UnidadOrganizacional[]).map(unidadOrganizacional => {
            return unidadOrganizacional;
          });
          return response;
        }),
        tap(response => {
          (response.content as UnidadOrganizacional[]).forEach(unidadOrganizacional => {});
        })
      );
    }

    createUnidadOrganizacional(unidadOrganizacional: UnidadOrganizacional): Observable<any>{         
        return this.http.post<any>(this.host, unidadOrganizacional).pipe(
          catchError(e => {
            console.log(e.error.mensaje);
            Swal.fire('Error al Crear', e.error.mensaje, 'error');
            return throwError(e);     
          })
        );
    }
    
    updateUnidadOrganizacional(unidadOrganizacional: UnidadOrganizacional):Observable<any> {
        return this.http.put<any>(`${this.host}/${unidadOrganizacional.iduo}`,unidadOrganizacional).pipe(
          catchError(e => {
            console.log(e.error.mensaje);
            Swal.fire('Error al editar ', e.error.mensaje,'error');
            return throwError(e);
          })
        );
    }
    
    deleteUnidadOrganizacional(unidadOrganizacional: UnidadOrganizacional):Observable<any> {
        return this.http.put<any>(`${this.host}/${unidadOrganizacional.iduo}`, unidadOrganizacional).pipe(
          catchError(e => {
            console.log(e.error.mensaje);
            Swal.fire('Error al Eliminar ', e.error.mensaje, 'error');
            return throwError(e);
          })
        );
    }

    getAllUnidadOrganizacionalByDa(idda: number):Observable<any>{
        return this.http.get<any>(`${this.host}/da/${idda}`);
    }

  }
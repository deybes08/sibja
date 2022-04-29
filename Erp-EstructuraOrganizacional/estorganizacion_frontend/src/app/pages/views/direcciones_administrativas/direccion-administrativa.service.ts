import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { DireccionAdministrativa } from '../../../entities/direccionadministrativa';
import { Entidad } from '../../../entities/entidad';

@Injectable({
    providedIn: 'root'
  })
  export class DireccionAdministrativaService {
    private host = `${environment.host_local}/api/da`;
    
    constructor(private http: HttpClient) { }
  
    getAllDireccionesAdministrativas(): Observable<DireccionAdministrativa[]> {
      return this.http.get<DireccionAdministrativa[]>(this.host);
    }
  
    getDireccionAdministrativa(idda: number):Observable<any>{
      return this.http.get<any>(`${this.host}/${idda}`);
    }

    getAllDireccionAdministrativaPage(page: number, parametrosBusqueda: object): Observable<any> {
      let descripcion = parametrosBusqueda["descripcion"];
      if(descripcion == null || descripcion === '' || descripcion === undefined){
        descripcion = "*";
      }
      let identidad = parametrosBusqueda["objetoEntidad"].identidad;
      return this.http.get(this.host + '/page/' + page  + '/' + identidad + '/' + descripcion).pipe(
        tap((response: any) => {
          (response.content as DireccionAdministrativa[]).forEach(direccionAdministrativa => {});
        }),
        map((response: any) => {
          (response.content as DireccionAdministrativa[]).map(direccionAdministrativa => {
            return direccionAdministrativa;
          });
          return response;
        }),
        tap(response => {
          (response.content as DireccionAdministrativa[]).forEach(direccionAdministrativa => {});
        })
      );
    }
    
    createDireccionAdministrativa(direccionAdministrativa: DireccionAdministrativa): Observable<any>{          
      return this.http.post<any>(this.host, direccionAdministrativa).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);     
        })
      );
    }
  
    updateDireccionAdministrativa(direccionAdministrativa: DireccionAdministrativa):Observable<any> {
      return this.http.put<any>(`${this.host}/${direccionAdministrativa.idda}`,direccionAdministrativa).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al editar ', e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
  
    deleteDireccionAdministrativa(direccionAdministrativa: DireccionAdministrativa):Observable<any> {
      return this.http.put<any>(`${this.host}/${direccionAdministrativa.idda}`, direccionAdministrativa).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Eliminar ', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
    
    getListaDaByEntidad(entidad: Entidad): Observable<DireccionAdministrativa[]> {
      return this.http.get<DireccionAdministrativa[]>(`${this.host}/entidad/${entidad.identidad}`);
    }
  }
  
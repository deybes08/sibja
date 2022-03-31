import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Cargo } from '../../../entities/cargo';

@Injectable({
    providedIn: 'root'
  })
  export class CargoService {
    private host = `${environment.host_local}/api/cargos`;
    
    constructor(private http: HttpClient) { }
  
    getAllCargos(): Observable<Cargo[]> {
      return this.http.get<Cargo[]>(this.host);
    }
  
    getCargo(idcargo: number):Observable<any>{
      return this.http.get<any>(`${this.host}/${idcargo}`);
    }

    getAllCargosPage(page: number, parametrosBusqueda: object): Observable<any> {
       /***************extraer variables del objeto******************/
       let descripcion = parametrosBusqueda["descripcion"];   
       /*************************************************************/
      return this.http.get(this.host + '/page/' + page  + '/' + descripcion).pipe(
        tap((response: any) => {
          (response.content as Cargo[]).forEach(cargo => {});
        }),
        map((response: any) => {
          (response.content as Cargo[]).map(cargo => {
            return cargo;
          });
          return response;
        }),
        tap(response => {
          (response.content as Cargo[]).forEach(cargo => {});
        })
      );
    }
    
    createCargo(cargo: Cargo): Observable<any>{          
      return this.http.post<any>(this.host, cargo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);     
        })
      );
    }
  
    updateCargo(cargo: Cargo):Observable<any> {
      return this.http.put<any>(`${this.host}/${cargo.idcargo}`,cargo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al editar ', e.error.mensaje,'error');
          return throwError(e);
        })
      );
    }
  
    deleteCargo(cargo: Cargo):Observable<any> {
      return this.http.put<any>(`${this.host}/${cargo.idcargo}`, cargo).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Eliminar ', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
      
  }
  
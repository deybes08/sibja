import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Puesto } from '../../../entities/puesto';
import { LoginService } from '../login/login.service';

@Injectable({
    providedIn: 'root'
  })
  export class PuestoService {
    private host = `${environment.host_local}/api/puestos`;    
    
    constructor(private http: HttpClient, private loginService: LoginService) { }
    
    getAllPuestos(): Observable<Puesto[]> {
      return this.http.get<Puesto[]>(this.host);
    }

    getAllPuestosPage(page: number, parametrosBusqueda: object): Observable<any> {
      /***************extraer variables del objeto******************/
      let descripcion = parametrosBusqueda["descripcion"];   
      /*************************************************************/
      return this.http.get(this.host + '/page/' + page  + '/' + descripcion).pipe(
        tap((response: any) => {
          (response.content as Puesto[]).forEach(puesto => {});
        }),
        map((response: any) => {
          (response.content as Puesto[]).map(puesto => {
            return puesto;
          });
          return response;
        }),
        tap(response => {
          (response.content as Puesto[]).forEach(puesto => {});
        })
      );
    }
      
    getPuesto(idpuesto: number):Observable<any>{
      return this.http.get<any>(`${this.host}/${idpuesto}`);
    }
    
    createPuesto(puesto: Puesto): Observable<any>{     
      puesto.estado = 1;           
      return this.http.post<any>(this.host, puesto).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Crear', e.error.mensaje, 'error');
          return throwError(e);     
        })
      );
    }
  
    updatePuesto(puesto: Puesto):Observable<any> {
      return this.http.put<any>(`${this.host}/${puesto.idpuesto}`,puesto).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al editar ', e.error.mensaje,'error');
          return throwError(e);    
        })
      );
    }
  
    deletePuesto(puesto: Puesto):Observable<any> {
      return this.http.put<any>(`${this.host}/${puesto.idpuesto}`, puesto).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          Swal.fire('Error al Eliminar ', e.error.mensaje, 'error');
          return throwError(e);
        })
      );
    }
      
  }
  
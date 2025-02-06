import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Embarazo } from './../../../../entities/bja/embarazo';
import { environment } from './../../../../../environments/environment';
import { EmbarazoDTO } from '../../../../entities/bja/embarazoDTO';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class EmbarazoService {

  private host = `${environment.host}/api/embarazo`;

  constructor(private http: HttpClient, private router: Router) { }

  getAllEmbarazo(): Observable<Embarazo[]> {
    return this.http.get<Embarazo[]>(this.host);
  }

  createEmbarazo(embarazo: EmbarazoDTO): Observable<any> {
    return this.http.post<any>(`${this.host}`, embarazo).pipe(
      catchError(e => {
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        if(e.error.codigo==2){
          this.router.navigate(
            [`/administradorSuppv/${embarazo.idPersona}`]
          );
        }  
        return throwError(e);
        console.log('Error: ', e);
      })
    );
  }

  updateEmbarazo(embarazo: Embarazo): Observable<any> {
    return this.http.put<any>(`${this.host}/${embarazo.idInscripcion}`, embarazo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteEmbarazo(embarazo: Embarazo): Observable<any> {
    return this.http.delete<any>(`${this.host}/${embarazo.idInscripcion}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getCorresponsabilidades(id:number): Observable<Embarazo[]> {
    return this.http.get<Embarazo[]>(`${this.host}/corresponsabilidades/${id}`);
  }

  getEmbarazoIdSubsidio(id:number): Observable<any> {
    return this.http.get<any>(`${this.host}/getEmbarazoIdSubsidio/${id}`);
  }

  getEmbarazoDetalleIdSubsidio(id:number): Observable<any> {
    return this.http.get<any>(`${this.host}/getEmbarazoDetalleIdSubsidio/${id}`);
  }
  

}

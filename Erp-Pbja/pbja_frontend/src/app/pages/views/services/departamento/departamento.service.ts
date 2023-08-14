import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { Departamento } from './../../../../entities/departamento';
import { environment } from './../../../../../environments/environment';
import { catchError } from 'rxjs/operators';
import swall from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class DepartamentoService {

  private host=`${environment.host_registrarSistema}/api/departamento`;

  constructor(private http: HttpClient) { }

  getAllDepartamentosActivos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/activos`);
  }

  getAllDepartamentosActivosReporte(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/reporteActivos`);
  }

  getAllDepartamentosUsuario(idusuario: number):Observable<any>{
    return this.http.get<any>(`${this.host}/departamentosUsuario/${idusuario}`).pipe(
      catchError(e=>{
        swall.fire('Error al obtener',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Departamento } from '../../../entities/deparatmento';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class DepartamentoService {

  private host=`${environment.host}/api/departamento`;

  constructor(private http: HttpClient) { }

  getAllDepartamentos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(this.host);
  }

  createDepartamento(deparatmento: Departamento):Observable<any>{
    return this.http.post<any>(`${this.host}`, deparatmento).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateDepartamento(departamento: Departamento):Observable<any>{
    return this.http.put<any>(`${this.host}/${departamento.idDepartamento}`, departamento).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteDepartamento(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getBuscarDepartamento(buscarDepartamento: string): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/buscar/${buscarDepartamento}`);
  }

  getAllDepartamentosActivos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/activos`);
  }

  getDepartamentosNoAsignados(idusuario: number): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}/noasignados/${idusuario}`);
  }
}

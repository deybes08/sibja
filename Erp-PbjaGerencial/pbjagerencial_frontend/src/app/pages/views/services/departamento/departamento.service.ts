import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Departamento } from '../../../../entities/departamento';
import { Departamento  as DepartamentoSibja} from './../../../../entities/sibja/departamento';
import { catchError } from 'rxjs/operators';
import swall from 'sweetalert2';
@Injectable({
  providedIn: 'root'
})
export class DepartamentoService {

  private host = `${environment.host}/api/departamento`;
  private hostDepartamentoSibja=`${environment.host_registrarSistema}/api/departamento`;
  
  constructor(private http: HttpClient) { }

  getAllDepartamentos(): Observable<Departamento[]> {
    return this.http.get<Departamento[]>(`${this.host}`);
  }

  getAllDepartamentosActivos(): Observable<DepartamentoSibja[]> {
    return this.http.get<DepartamentoSibja[]>(`${this.hostDepartamentoSibja}/activos`);
  }

  getAllDepartamentosUsuario(idusuario: number):Observable<any>{
    return this.http.get<any>(`${this.hostDepartamentoSibja}/departamentosUsuario/${idusuario}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swall.fire('Error al obtener',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

}

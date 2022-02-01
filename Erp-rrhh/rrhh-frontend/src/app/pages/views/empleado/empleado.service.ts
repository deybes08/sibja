import { HttpClient, HttpEvent, HttpHeaders, HttpRequest } from '@angular/common/http';
import { EventEmitter, Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { Empleado } from '../../../entities/empleado';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { FilePersonal } from '../../../entities/filepersonal';

@Injectable({
  providedIn: 'root'
})
export class EmpleadoService {
  empleados: Empleado[];
  empleado: Empleado;

  private _notificarUpload = new EventEmitter<any>();
  private host = `${host_local}/api/empleado`;

  constructor(private http: HttpClient, private loginService: LoginService) { }

  getAllEmpleados(): Observable<Empleado[]> {
    return this.http.get<Empleado[]>(this.host);
  }

  get notificarUpload(): EventEmitter<any> {
    return this._notificarUpload;
  }  

  getEmpleado(idpersona: number): Observable<Empleado> {
    return this.http.get<any>(`${this.host}/${idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAllEmpleadosByNombre(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let nombre = parametrosBusqueda["nombre"];
    /*************************************************************/
    return this.http.get(this.host + '/page/' + page  + '/' + nombre).pipe(
      tap((response: any) => {
        (response.content as Empleado[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Empleado[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Empleado[]).forEach(empleado => {});
      })
    );
  }

  getDocumentoByNroDocumento(nroDocumento: string): Observable<any> {
    return this.http.get<any>(this.host + "/documento/" + nroDocumento);
  }

  getDocumentoByNroDocumentoAndComplemento(nroDocumento: string, complemento: string): Observable<any> {
    return this.http.get<any>(this.host + "/documento/" + nroDocumento + "/complemento/" + complemento);
  }

  getByIdTipoDocumento(idTipoDocumento: number): Observable<any> {
    return this.http.get<any>(this.host + "/idtipodocumento/" + idTipoDocumento);
  }

  createEmpleado(empleado: Empleado): Observable<any> {
    return this.http.post<any>(this.host, empleado).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  updateEmpleado(empleado: Empleado): Observable<any> {
    return this.http.put<any>(`${this.host}/${empleado.idpersona}`, empleado).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  /*deleteEmpleado(empleado: Empleado): Observable<any> {
    return this.http.delete<any>(`${this.host}/${empleado.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }*/
  
  subirFoto(archivo: File, id): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);
    formData.append('id', id);
    console.log("subiendo:"+formData);

    let httpHeaders = new HttpHeaders();
    let token = this.loginService.token;
    if (token != null) {
      httpHeaders = httpHeaders.append('Authorization', 'Bearer' + token);
    }

    const req = new HttpRequest('POST', `${this.host}/upload`, formData, {
      reportProgress: true,
      headers: httpHeaders
    });

    return this.http.request(req);
  }
}
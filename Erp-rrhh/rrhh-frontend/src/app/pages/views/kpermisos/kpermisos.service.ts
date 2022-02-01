import { HttpClient, HttpEvent, HttpHeaders, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { host_rrhh, siglaSistema } from '../../../config/constantes';
import { Menu } from '../../../entities/menu';
import { Observable, throwError } from 'rxjs';
import { LoginService } from '../login/login.service';
import swal from 'sweetalert2';
import { Kpermiso } from '../../../entities/kpermiso';
import { FilePersonal } from '../../../entities/filepersonal';
import { catchError, map, tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class KpermisosService {
  //private host=`${host_rrhh}/api/kpermisos`;
  private host=`${host_rrhh}/api/permiso`;

  private sigla = `${siglaSistema}`;

  constructor(private http: HttpClient, private loginService: LoginService) { }

  getAllPermisos(): Observable<Kpermiso[]> {
    return this.http.get<Kpermiso[]>(`${this.host}`);
  }

  getAllPermisoByUsuario(idusuario:number):Observable<Kpermiso[]>{
    return this.http.get<Kpermiso[]>(`${this.host}/usuario/${idusuario}`)
  }

  getAllPermisosByEstado(valorListaEstado:string, idusuario:number):Observable<Kpermiso[]>{
    return this.http.get<Kpermiso[]>(`${this.host}/estado/${valorListaEstado}/${idusuario}`)
  }

  getFilePersonal(page: number, parametrosBusqueda: object):Observable<any>{
    /***************extraer variables del objeto******************/
    let idusuario = parametrosBusqueda["idusuario"];
    /*************************************************************/
    return this.http.get(`${host_rrhh}/api/` + 'filepersonal/' + idusuario).pipe(
      tap((response: any) => {
        (response.content as FilePersonal);
      }),
      tap(response => {
        (response.content as FilePersonal);
      })
    );
  }

  getPermisos(page: number, parametrosBusqueda: object):Observable<any>{
    /***************extraer variables del objeto******************/
    let idusuario = parametrosBusqueda["idusuario"];
    let estado = parametrosBusqueda["estado"];
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaTermino = parametrosBusqueda["fechaTermino"];
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaTermino = parametrosBusqueda["horaTermino"];

    var ruta = "";

    if(fechaInicio == undefined || fechaInicio == null || fechaInicio == ""){fechaInicio = "1899-01-01";}
    if(fechaTermino == undefined || fechaTermino == null || fechaTermino == ""){fechaTermino = "9999-12-31";}
    if(horaInicio == undefined || horaInicio == null || horaInicio == ""){horaInicio = "00:00";}
    if(horaTermino == undefined || horaTermino == null || horaTermino == ""){horaTermino = "23:59";}
    if(estado == "Todos" || estado == undefined || estado == "*"){
      ruta = this.host + '/filepersonal/' + page  + '/' + idusuario + '/' + fechaInicio + '/' + fechaTermino + '/' + horaInicio + '/' + horaTermino;
    }else{
      ruta = this.host + '/filepersonal/' + page  + '/' + idusuario + '/' + estado + '/' + fechaInicio + '/' + fechaTermino + '/' + horaInicio + '/' + horaTermino;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Kpermiso[]).forEach(kpermiso => {});
      }),
      map((response: any) => {
        (response.content as Kpermiso[]).map(kpermiso => {
          return kpermiso;
        });
        return response;
      }),
      tap(response => {
        (response.content as Kpermiso[]).forEach(kpermiso => {});
      })
    );
  }

  getAutorizacionPermisoPersonal(idusuario:number, fechaInicioPeriodo:string, fechaTerminoPeriodo:string):Observable<any>{
    return this.http.get<any>(`${this.host}/verificacionpermisopersonal/${idusuario}/${fechaInicioPeriodo}/${fechaTerminoPeriodo}`);
  }


  createKpermiso(kpermiso: Kpermiso): Observable<any> {
    return this.http.post<any>(this.host, kpermiso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateKpermiso(kpermiso: Kpermiso): Observable<any> {
    return this.http.put<any>(`${this.host}/${kpermiso.idJustificacion}`, kpermiso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteKpermiso(id: number, kpermiso: Kpermiso): Observable<any> {
    return this.http.put<any>(`${this.host}/eliminar/${id}`, kpermiso).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  /*getListaKpermiso(): Observable<Kpermiso[]> {
    return this.http.get<Kpermiso[]>(this.host + '/lista');
  }*/
}
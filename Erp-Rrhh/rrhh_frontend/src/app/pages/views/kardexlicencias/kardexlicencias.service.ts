import { HttpClient, HttpEvent, HttpHeaders, HttpRequest } from '@angular/common/http';
import { EventEmitter, Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { siglaSistema } from '../../../config/constantes';
import { FilePersonal } from '../../../entities/filepersonal';
import { KardexLicencia } from '../../../entities/kardexlicencia';
import { LoginService } from '../login/login.service';

@Injectable({
  providedIn: 'root'
})
export class KardexlicenciasService {
  private host=`${environment.host}/api/licencia`;

  private sigla = `${siglaSistema}`;
  private _notificarUpload = new EventEmitter<any>();

  constructor(private http: HttpClient, private loginService: LoginService) { }

  get notificarUpload(): EventEmitter<any> {
    return this._notificarUpload;
  }  

  getAllPermisos(): Observable<KardexLicencia[]> {
    return this.http.get<KardexLicencia[]>(`${this.host}`);
  }

  getAllPermisoByUsuario(idusuario:number):Observable<KardexLicencia[]>{
    return this.http.get<KardexLicencia[]>(`${this.host}/usuario/${idusuario}`)
  }

  getAllPermisosByEstado(valorListaEstado:string, idusuario:number):Observable<KardexLicencia[]>{
    return this.http.get<KardexLicencia[]>(`${this.host}/estado/${valorListaEstado}/${idusuario}`)
  }

  getFilePersonal(page: number, parametrosBusqueda: object):Observable<any>{
    /***************extraer variables del objeto******************/
    let idusuario = parametrosBusqueda["idusuario"];
    /*************************************************************/
    return this.http.get(`${environment.host}/api/` + 'filepersonal/' + idusuario).pipe(
      tap((response: any) => {
        (response.content as FilePersonal);
      }),
      tap(response => {
        (response.content as FilePersonal);
      })
    );
  }

  getLicencias(page: number, parametrosBusqueda: object):Observable<any>{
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
        (response.content as KardexLicencia[]).forEach(kardexlicencia => {});
      }),
      map((response: any) => {
        (response.content as KardexLicencia[]).map(kardexlicencia => {
          return kardexlicencia;
        });
        return response;
      }),
      tap(response => {
        (response.content as KardexLicencia[]).forEach(kardexlicencia => {});
      })
    );
  }

  subirArchivo(archivo: File): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);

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

  createKardexLicencia(kardexlicencia: KardexLicencia): Observable<any> {
    return this.http.post<any>(this.host, kardexlicencia).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateKardexLicencia(kardexlicencia: KardexLicencia): Observable<any> {
    return this.http.put<any>(`${this.host}/${kardexlicencia.idJustificacion}`, kardexlicencia).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteKardexLicencia(id: number, kardexlicencia: KardexLicencia): Observable<any> {
    return this.http.put<any>(`${this.host}/eliminar/${id}`, kardexlicencia).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  /*getListaKardexLicencia(): Observable<KardexLicencia[]> {
    return this.http.get<KardexLicencia[]>(this.host + '/lista');
  }*/
}

import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { Contrato } from '../../../entities/contrato';
import { DireccionAdministrativa } from '../../../entities/direccionadministrativa';
import { Empleado } from '../../../entities/empleado';
import { Entidad } from '../../../entities/entidad';
import { FilePersonal } from '../../../entities/filepersonal';
import { Planta } from '../../../entities/planta';
import { RecindirCondicionLaboral } from '../../../entities/recindircondicionlaboral';
import { TipoContrato } from '../../../entities/tipocontrato';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';
import {LoginService} from '../login/login.service';

@Injectable({
  providedIn: 'root'
})
export class CondicionlaboralService {

  private host = `${environment.host}/api/condicionlaboral`;
  private host_eo = `${environment.host_eo}/api/`;

  constructor(private http: HttpClient) { }

  getFilePersonal(empleado: Empleado): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(this.host + '/filepersonal/' + empleado.idpersona);
  }

  getCondicionLaboral(filepersonal: FilePersonal): Observable<CondicionLaboral> {
    return this.http.get<CondicionLaboral>(`${this.host}/activo/${filepersonal.idFilePersonal}`);
  }

  getCondicionLaboralVigente(condicionLaboral: CondicionLaboral): Observable<Contrato> {
    return this.http.get<Contrato>(`${this.host}/${condicionLaboral.idCondicionLaboral}`);
  }

  getContratoByTipoContratoAndFilePersonal(tipoContrato: TipoContrato, filePersonal: FilePersonal, page: number): Observable<any> {

    return this.http.get(`${this.host}/contrato/${page}/${tipoContrato.idTipoContrato}/${filePersonal.idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Contrato[]).forEach(contrato => {});
      }),
      map((response: any) => {
        (response.content as Contrato[]).map(contrato => {
          return contrato;
        });
        return response;
      }),
      tap(response => {
        (response.content as Contrato[]).forEach(contrato => {});
      })
    );
  }

  getPlantaByFilePersonal(page: number, filePersonal: FilePersonal): Observable<any> {
    return this.http.get(`${this.host}/planta/${page}/${filePersonal.idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Planta[]).forEach(planta => {});
      }),
      map((response: any) => {
        (response.content as Planta[]).map(planta => {
          return planta;
        });
        return response;
      }),
      tap(response => {
        (response.content as Planta[]).forEach(planta => {});
      })
    );
  }

  createPlanta(planta: Planta): Observable<any> {
    return this.http.post<any>(`${this.host}/planta`, planta).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  createContrato(contrato: Contrato): Observable<any> {
    return this.http.post<any>(`${this.host}/contrato`, contrato).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  editContrato(contrato: Contrato): Observable<any> {
    return this.http.put<any>(`${this.host}/contrato/${contrato.idCondicionLaboral}`, contrato).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  getAllEntidad(): Observable<Entidad[]> {
    return this.http.get<Entidad[]>(`${this.host_eo}entidad`);
  }

  getListaDaByEntidad(entidad: Entidad): Observable<DireccionAdministrativa[]> {
    return this.http.get<DireccionAdministrativa[]>(`${this.host_eo}da/entidad/${entidad.identidad}`);
  }

  getAllUnidadOrganizacionalByDa(idda: number):Observable<any>{
    return this.http.get<any>(`${this.host_eo}uo/da/${idda}`);
  }

  getDetalleOrganigrama(unidadOrganizacional: UnidadOrganizacional):Observable<any>{
    return this.http.get<any>(`${this.host_eo}organigramaDetalle/detalleuo/${unidadOrganizacional.iduo}`);
  }

  getDetalleOrganigramaItem(unidadOrganizacional: UnidadOrganizacional):Observable<any>{
    return this.http.get<any>(`${this.host_eo}organigramaDetalle/detalleuo/item/${unidadOrganizacional.iduo}`);
  }

  getDetalleOrganigramaEventual(unidadOrganizacional: UnidadOrganizacional):Observable<any>{
    return this.http.get<any>(`${this.host_eo}organigramaDetalle/detalleuo/eventual/${unidadOrganizacional.iduo}`);
  }

  getListPlantasCondicionLaboral(page: number, filepersonal: FilePersonal): Observable<any> {
    return this.http.get(`${this.host}/planta/${page}/${filepersonal.idFilePersonal}`).pipe(
      tap((response: any) => {
        (response.content as Planta[]).forEach(planta => {});
      }),
      map((response: any) => {
        (response.content as Planta[]).map(planta => {
          return planta;
        });
        return response;
      }),
      tap(response => {
        (response.content as Planta[]).forEach(item => {});
      })
    );
  }

  createRecindirCondicionLaboral(recindirCondicionLaboral: RecindirCondicionLaboral): Observable<any> {
    return this.http.post<any>(`${this.host}/recindir`, recindirCondicionLaboral).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createRecindirCondicionLaboralPlanta(recindirCondicionLaboral: RecindirCondicionLaboral): Observable<any> {
    return this.http.post<any>(`${this.host}/recindirplanta`, recindirCondicionLaboral).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getDetalleOrganigramaById(id: number):Observable<any>{
    return this.http.get<any>(`${this.host_eo}organigramaDetalle/${id}`);
  }

  subirRespaldo(archivo: File, idCondicionLaboral: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldo', archivo);
    formData.append('idCondicionLaboral', idCondicionLaboral.toString());
    const request = new HttpRequest('PUT', `${this.host}/respaldo/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

  getContratosWithRutaRespaldo(filePersonal: FilePersonal): Observable<Contrato[]> {
    return this.http.get<Contrato[]>(`${this.host}/contratosrutarespaldo/${filePersonal.idFilePersonal}`);
  }

  getPlantaWithRutaRespaldo(filePersonal: FilePersonal): Observable<Planta[]> {
    return this.http.get<Planta[]>(`${this.host}/plantarutarespaldo/${filePersonal.idFilePersonal}`);
  }

}

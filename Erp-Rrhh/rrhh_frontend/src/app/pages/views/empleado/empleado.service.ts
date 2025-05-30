import { HttpClient, HttpEvent, HttpHeaders, HttpRequest } from '@angular/common/http';
import { EventEmitter, Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Administrativo } from '../../../entities/Administrativo';
import { Empleado } from '../../../entities/empleado';
import { Medico } from '../../../entities/Medico';
import { LoginService } from '../login/login.service';
import { httpOptionsPDF } from '../../../config/constantes';
import { ParametrosReporteEmpleados } from '../../../entities/ParametrosReporteEmpleados';
import { BirtDayEmpleadoDTO } from '../../../entitiesDto/BirtDayEmpleadoDTO';

@Injectable({
  providedIn: 'root'
})
export class EmpleadoService {
  empleados: Empleado[];
  empleado: Empleado;

  private _notificarUpload = new EventEmitter<any>();
  private _notificarUploadMedico = new EventEmitter<any>();

  private host = `${environment.host}/api/empleado`;

  constructor(private http: HttpClient, private loginService: LoginService) { }

  getAllEmpleados(): Observable<Empleado[]> {
    return this.http.get<Empleado[]>(this.host);
  }

  get notificarUpload(): EventEmitter<any> {
    return this._notificarUpload;
  }

  get notificarUploadMedico(): EventEmitter<any> {
    return this._notificarUploadMedico;
  }

  getEmpleado(idpersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getMedico(idpersona: number): Observable<any> {
    return this.http.get<any>(`${this.host}/medico/${idpersona}`).pipe(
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
    return this.http.get(this.host + '/page/' + page + '/' + nombre).pipe(
      tap((response: any) => {
        (response.content as Empleado[]).forEach(empleado => { });
      }),
      map((response: any) => {
        (response.content as Empleado[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Empleado[]).forEach(empleado => { });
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

  createAdministrativo(administrativo: Administrativo): Observable<any> {
    return this.http.post<any>(`${this.host}/administrativo`, administrativo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  createMedico(medico: Medico): Observable<any> {
    return this.http.post<any>(`${this.host}/medico`, medico).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  updateAdministrativo(administrativo: Administrativo): Observable<any> {
    return this.http.put<any>(`${this.host}/administrativo/${administrativo.idpersona}`, administrativo).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateMedico(medico: Medico): Observable<any> {
    return this.http.put<any>(`${this.host}/medico/${medico.idpersona}`, medico).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  subirFoto(archivo: File, id): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);
    formData.append('id', id);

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

  subirFotoAdministrativo(archivo: File, id): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);
    formData.append('id', id);

    let httpHeaders = new HttpHeaders();
    let token = this.loginService.token;
    if (token != null) {
      httpHeaders = httpHeaders.append('Authorization', 'Bearer' + token);
    }

    const req = new HttpRequest('POST', `${this.host}/administrativo/upload`, formData, {
      reportProgress: true,
      headers: httpHeaders
    });

    return this.http.request(req);
  }

  subirFotoMedico(archivo: File, id): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('archivo', archivo);
    formData.append('id', id);

    let httpHeaders = new HttpHeaders();
    let token = this.loginService.token;
    if (token != null) {
      httpHeaders = httpHeaders.append('Authorization', 'Bearer' + token);
    }

    const req = new HttpRequest('POST', `${this.host}/medico/upload`, formData, {
      reportProgress: true,
      headers: httpHeaders
    });

    return this.http.request(req);
  }

  subirArchivoImportacion(archivo: File): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('file', archivo);

    let httpHeaders = new HttpHeaders();
    let token = this.loginService.token;
    if (token != null) {
      httpHeaders = httpHeaders.append('Authorization', 'Bearer' + token);
    }

    return this.http.post<any>(`${this.host}/uploadFile`, formData, { headers: httpHeaders }).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  importacionDatosDependiente(archivo: File): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('file', archivo);

    let httpHeaders = new HttpHeaders();
    let token = this.loginService.token;
    if (token != null) {
      httpHeaders = httpHeaders.append('Authorization', 'Bearer' + token);
    }

    return this.http.post<any>(`${environment.host}/api/dependiente/upload`, formData, { headers: httpHeaders }).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  importacionDatosAdministrativos(archivo: File): Observable<HttpEvent<{}>> {
    let formData = new FormData();
    formData.append('file', archivo);

    let httpHeaders = new HttpHeaders();
    let token = this.loginService.token;
    if (token != null) {
      httpHeaders = httpHeaders.append('Authorization', 'Bearer' + token);
    }

    return this.http.post<any>(`${this.host}/import/admin`, formData, { headers: httpHeaders }).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al importar datos', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getEmpleadoAdministrativoByDescripcion(buscar: string, page: number, estado: string): Observable<any> {
    return this.http.get<any>(`${this.host}/administrativo/page/${page}/${buscar}/${estado}`);
  }

  getEmpleadoMedicoByDescripcion(buscar: string, page: number, estado: string): Observable<any> {
    return this.http.get<any>(`${this.host}/medico/page/${page}/${buscar}/${estado}`);
  }

  getReporteEmpleados(tipo: string, personal: string, estado: string): Observable<any> {
    return this.http.get<any>(`${this.host}/reporte/${tipo}/${personal}/${estado}`, httpOptionsPDF);
  }

  getReporteEmpleadosExcel(parametrosReporte: ParametrosReporteEmpleados): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte/excel`, parametrosReporte, httpOptionsPDF);
  }

  getEmpleadoMedicoInfraestructura(buscar: string, page: number, id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/medico/infraestructura/${page}/${buscar}/${id}`);
  }

  getEmpleadoAdministrativoInfraestructura(buscar: string, page: number, id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/administrativo/infraestructura/${page}/${buscar}/${id}`);
  }


  getReporteMedicosCoordinacion(tipo: string, id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/reporte/medico/${tipo}/${id}`, httpOptionsPDF);
  }

  getCodigoMaximoMedico(nroDocumento: string): Observable<any> {
    return this.http.get<Empleado[]>(`${this.host}/codigoMaximo/medico/${nroDocumento}`);
  }

  getCodigoMaximoAdministrativo(nroDocumento: string): Observable<any> {
    return this.http.get<Empleado[]>(`${this.host}/codigoMaximo/administrativo/${nroDocumento}`);
  }

  getReporteMedicosCoordinacionExcel(iduo: number): Observable<any> {
    return this.http.get<any>(`${this.host}/reporte/medico/coordinacion/${iduo}`, httpOptionsPDF);
  }

  getEmpleadoMedicoInfraestructuraCondicion(buscar: string, page: number, id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/medicoInfraestructura/${page}/${buscar}/${id}`);
  }

  getEmpleadoAdministrativoInfraestructuraCondicion(buscar: string, page: number, id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/administrativoInfraestructura/${page}/${buscar}/${id}`);
  }

  getAllEmpleadosBirtDay(idInfraestructura: number): Observable<BirtDayEmpleadoDTO[]> {
    return this.http.get<BirtDayEmpleadoDTO[]>(`${this.host}/birtDay/${idInfraestructura}`);
  }
}

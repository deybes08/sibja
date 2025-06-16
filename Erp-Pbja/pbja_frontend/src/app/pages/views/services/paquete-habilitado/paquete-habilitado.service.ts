import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from './../../../../../environments/environment';
import { PaqueteHabilitado } from '../../../../entities/suppv/paqueteHabilitado';
import { PaqueteHabilitadoDTO } from '../../../../entities/suppv/paqueteHabilitadoDTO';
import { Router } from '@angular/router';
import { DetallePaqueteDTO } from '../../../../entities/Dto/DetallePaqueteDTO';

@Injectable({
  providedIn: 'root'
})
export class PaqueteHabilitadoService {

  private host = `${environment.host}/api/paqueteHabilitado`;
  private hostServicioSedem = `${environment.hostServicioSedem}/api/v1/paqueteHabilitado`;

  constructor(private http: HttpClient, private router: Router) { }

  getDetallePaqueteHabilitado(idSubsidio: number): Observable<DetallePaqueteDTO[]> {
    return this.http.get<DetallePaqueteDTO[]>(`${this.host}/detalle/${idSubsidio}`);
  }

  getAllPaqueteHabilitado(): Observable<PaqueteHabilitado[]> {
    return this.http.get<PaqueteHabilitado[]>(this.host);
  }

  getPaqueteHabilitado(idPaqueteHabilitado: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idPaqueteHabilitado}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createPaqueteHabilitado(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.post<any>(this.host, paqueteHabilitado).pipe(
      catchError(e => {
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        if(e.error.codigo==2){
          this.router.navigate(
            [`/administradorSuppv/${paqueteHabilitado.idPersona}`]
          );
        }
        return throwError(e);
      })
    );
  }

  createPaqueteHabilitadoDetalle(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.post<any>(`${this.host}/detalleSubsidio`, paqueteHabilitado).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updatePaqueteHabilitado(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.put<any>(`${this.host}/${paqueteHabilitado.idPaqueteHabilitado}`, paqueteHabilitado).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deletePaqueteHabilitado(paqueteHabilitado: PaqueteHabilitado): Observable<any> {
    return this.http.delete<any>(`${this.host}/${paqueteHabilitado.idPaqueteHabilitado}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getPaqueteHabilitadoBeneficiario(idPersona: number): Observable<PaqueteHabilitado[]> {
    return this.http.get<PaqueteHabilitado[]>(`${this.host}/beneficiario/${idPersona}`);
  }

  calcularFechaVigencia(id: number, fechaControl:string): Observable<any> {
    return this.http.get<any>(`${this.host}/calcularFechaVigencia/${id}/${fechaControl}`);
  }

  getPaqueteHablitado(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`);
  }

  servicioSedem(buscarBeneficiario: any): Observable<any> {

    let documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != undefined && buscarBeneficiario.complemento != '' && buscarBeneficiario.complemento != null) {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.hostServicioSedem}/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  servicioSedemTodos(buscarBeneficiario: any): Observable<any> {
    console.log('Ingresa al servicio');
    let documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != undefined && buscarBeneficiario.complemento != '' && buscarBeneficiario.complemento != null) {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.hostServicioSedem}/todos/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createPaqueteHabilitadoValidacion(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.post<any>(`${this.host}/validacion`, paqueteHabilitado).pipe(
      catchError(e => {
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        if(e.error.codigo==2){
          this.router.navigate(
            [`/administradorSuppv/${paqueteHabilitado.idPersona}`]
          );
        }
        return throwError(e);
      })
    );
  }

  createPaqueteHabilitadoDetalleValidacion(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.post<any>(`${this.host}/validacion/detalleSubsidio`, paqueteHabilitado).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePaqueteHabilitadoValidacion(paqueteHabilitado: PaqueteHabilitadoDTO): Observable<any> {
    return this.http.put<any>(`${this.host}/validacion/${paqueteHabilitado.idPaqueteHabilitado}`, paqueteHabilitado).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getPaqueteHabilitadoVigentes(param: number): Observable<any> {
    return this.http.get<any>(`${this.host}/paqueteHabilitadosVigentes/${param}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Obtener Datos', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

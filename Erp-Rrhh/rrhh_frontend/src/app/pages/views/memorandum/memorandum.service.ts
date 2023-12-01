import {HttpClient, HttpEvent, HttpRequest} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { AsignacionMunicipio } from '../../../entities/AsignacionMunicipio';
import { Medico } from '../../../entities/Medico';
import { Memorandum } from '../../../entities/memorandum';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class MemorandumService {

  private host = `${environment.host}/api/memorandum`;
  private hostDesignacion = `${environment.host}/api/memorandumDesignacion`;

  constructor(private http: HttpClient) { }

  getAllMemorandum(): Observable<Memorandum[]> {
    return this.http.get<Memorandum[]>(this.host);
  }

  getAllMemorandumActivo(IdPersona: number): Observable<Memorandum[]> {
    return this.http.get<Memorandum[]>(`${this.host}/activo/${IdPersona}`);
  }

  createMemorandum(memorandum: Memorandum): Observable<any> {
    return this.http.post<any>(this.host, memorandum).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createMemorandumLlamadaFelicitacion(memorandum: Memorandum): Observable<any> {
    return this.http.post<any>(`${this.host}/llamadaAtencionFelicitacion`, memorandum).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateMemorandum(memorandum: Memorandum): Observable<any> {
    return this.http.put<any>(`${this.host}/${memorandum.idMemorandum}`, memorandum).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteMemorandum(memorandum: Memorandum): Observable<any> {
    return this.http.delete<any>(`${this.host}/${memorandum.idMemorandum}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getMemorandumByTipoMemorandum(page: number, idTipoMemorandum: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${idTipoMemorandum}/${idFilePersonal}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as Memorandum[]).forEach(memorandum => {});
      }),
      map((response: any) => {
        (response.content as Memorandum[]).map(memorandum => {
          return memorandum;
        });
        return response;
      }),
      tap(response => {
        (response.content as Memorandum[]).forEach(memorandum => {});
      })
    );
  }

  createMemorandumDesignacion(memorandumDesignacion: MemorandumDesigancion): Observable<any> {
    return this.http.post<any>(this.hostDesignacion, memorandumDesignacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateMemorandumDesignacion(memorandumDesignacion: MemorandumDesigancion): Observable<any> {
    return this.http.put<any>(`${this.hostDesignacion}/${memorandumDesignacion.idMemorandum}`, memorandumDesignacion).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getMemorandumDesignacionByTipoMemorandum(page: number, idTipoMemorandum: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.hostDesignacion}/page/${page}/${idTipoMemorandum}/${idFilePersonal}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as MemorandumDesigancion[]).forEach(memorandumDesignacion => {});
      }),
      map((response: any) => {
        (response.content as MemorandumDesigancion[]).map(memorandumDesignacion => {
          return memorandumDesignacion;
        });
        return response;
      }),
      tap(response => {
        (response.content as MemorandumDesigancion[]).forEach(memorandumDesigancion => {});
      })
    );
  }

  getAllMuncicipiosAsignadosByMemorandum(memorandumDesignacion: MemorandumDesigancion): Observable<AsignacionMunicipio[]> {
    return this.http.get<AsignacionMunicipio[]>(`${this.hostDesignacion}/municipiosAsignados/${memorandumDesignacion.idMemorandum}`);
  }

  createAsignacionMunicipio(asignacionMuncipio: AsignacionMunicipio): Observable<any> {
    return this.http.post<any>(`${this.hostDesignacion}/asignacionMunicipio`, asignacionMuncipio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateAsignacionMunicipio(asignacionMuncipio: AsignacionMunicipio): Observable<any> {
    return this.http.put<any>(`${this.hostDesignacion}/asignacionMunicipio/${asignacionMuncipio.idAsignacionMunicipio}`, asignacionMuncipio).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getMemorandumDesignacionActivo(medico: Medico): Observable<MemorandumDesigancion> {
    return this.http.get<MemorandumDesigancion>(`${this.hostDesignacion}/activo/${medico.idpersona}`);
  }

  getReporteAsignacion(id:number): Observable<any> {
    return this.http.get<any>(`${this.hostDesignacion}/reporte/${id}`, httpOptionsPDF);
  }

  cerrarAsignacionMunicipio(id: number): Observable<any> {
    return this.http.get<any>(`${this.hostDesignacion}/cerrar/${id}`);
  }

  subirRespaldo(archivo: File, idMemorandum: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldo', archivo);
    formData.append('idMemorandum', idMemorandum.toString());
    const request = new HttpRequest('PUT', `${this.host}/respaldo/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {
        console.error(e.error.message);
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

  subirRespaldoPDF(archivo: File, idMemorandum: number): Observable<HttpEvent<{}>> {
    const formData =  new FormData();
    formData.append('respaldo', archivo);
    formData.append('idMemorandum', idMemorandum.toString());
    const request = new HttpRequest('PUT', `${this.host}/respaldoPDF/`, formData, { reportProgress: true });

    return this.http.request(request).pipe(
      catchError((e) => {       
        swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }
  
  listarMemorandumsByIdFilePersonal(idFilePersonal: number): Observable<Memorandum[]> {
    return this.http.get<Memorandum[]>(`${this.host}/file/${idFilePersonal}`);
  }

  getAllMemorandumsByIdFilePersonal(idFilePersonal: number): Observable<Memorandum[]> {
    return this.http.get<Memorandum[]>(`${this.host}/all/${idFilePersonal}`);
  }

  /**
   * Lista todos los memorandums sin filtrar el tipo de memorandum
   * @param page
   * @param idFilePersonal
   * @param buscar
   */
  findByMemorandumsByFilePersonal(page: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${idFilePersonal}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as Memorandum[]).forEach(memorandum => {});
      }),
      map((response: any) => {
        (response.content as Memorandum[]).map(memorandum => {
          return memorandum;
        });
        return response;
      }),
      tap(response => {
        (response.content as Memorandum[]).forEach(memorandum => {});
      })
    );
  }

  getAllMemorandumsDesignacion(page: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.hostDesignacion}/page/${page}/${idFilePersonal}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as MemorandumDesigancion[]).forEach(memorandumDesignacion => {});
      }),
      map((response: any) => {
        (response.content as MemorandumDesigancion[]).map(memorandumDesignacion => {
          return memorandumDesignacion;
        });
        return response;
      }),
      tap(response => {
        (response.content as MemorandumDesigancion[]).forEach(memorandumDesignacion => {});
      })
    );
  }

  updateBajaMemorandumDesignacion(memorandum: Memorandum): Observable<any> {
    return this.http.put<any>(`${this.hostDesignacion}/baja/${memorandum.idMemorandum}`, memorandum).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateHabilitarMemorandum(idPersona: number): Observable<any> {
    return this.http.put<any>(`${this.hostDesignacion}/habilitar/${idPersona}`, null).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        if( e.error.status == 409) {}
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getMunicipiosActivosMemorandum(memorandum: Memorandum): Observable<AsignacionMunicipio[]> {
    return this.http.get<AsignacionMunicipio[]>(`${this.hostDesignacion}/municipiosActivos/${memorandum.idMemorandum}`);
  }

  obtenerPdf(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/obtenerPDF/${id}`);
  }

}

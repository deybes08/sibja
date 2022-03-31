import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { EscalaSalarial } from '../../../entities/escalasalarial';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';
import { Gestion } from '../../../entities/gestion';
import { OrganoFinanciador } from '../../../entities/organofinanciador';

@Injectable({
  providedIn: 'root'
})
export class EscalasalarialService {
  private host = `${environment.host_local}/api/escalaSalarial`;
  private host_reg = `${environment.host}/api/gestion`;

  constructor(private http: HttpClient) { }

  getAllGestion(): Observable<Gestion[]> {
    return this.http.get<Gestion[]>(this.host_reg);
  }

  getAllEscalaSalarial(): Observable<EscalaSalarial[]> {
    return this.http.get<EscalaSalarial[]>(this.host);
  }

  getAllEscalaSalarialPage(page: number, parametrosBusqueda: object): Observable<any> {
    let idGestion = parametrosBusqueda["idGestion"];
    
    return this.http.get(`${this.host}/page/${page}/${idGestion}`).pipe(
      tap((response: any) => {
        (response.content as EscalaSalarial[]).forEach(escalaSalarial => {});
      }),
      map((response: any) => {
        (response.content as EscalaSalarial[]).map(escalaSalarial => {
          return escalaSalarial;
        });
        return response;
      }),
      tap(response => {
        (response.content as EscalaSalarial[]).forEach(escalaSalarial => {});
      })
    );
  }
  
  createEscalaSalarial(escalaSalarial: EscalaSalarial): Observable<any>{          
    return this.http.post<any>(this.host, escalaSalarial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);     
      })
    );
  }

  updateEscalaSalarial(escalaSalarial: EscalaSalarial):Observable<any> {
    return this.http.put<any>(`${this.host}/${escalaSalarial.idEscalaSalarial}`,escalaSalarial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al editar ', e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getEscalaSalarial(escalaSalarial: EscalaSalarial): Observable<EscalaSalarial> {
    return this.http.get<EscalaSalarial>(`${this.host}/vigente/${escalaSalarial.organoFinanciador.idOrganoFinanciador}`);
  }

  getOrganoFinanciadorByFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<OrganoFinanciador[]> {
    return this.http.get<OrganoFinanciador[]>(`${this.host}/organoFinaciador/${fuenteFinanciamiento.idFuenteFinanciamiento}`);
  }

  getAllEscalaSalarialVigente(): Observable<EscalaSalarial[]> {
    return this.http.get<EscalaSalarial[]>(`${this.host}/vigente`);
  }
}

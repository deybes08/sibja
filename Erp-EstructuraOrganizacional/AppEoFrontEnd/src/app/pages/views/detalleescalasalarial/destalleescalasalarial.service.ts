import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { DetalleEscalaSalarial } from '../../../entities/detalleescalasalarial';
import Swal from 'sweetalert2';
import { Gestion } from '../../../entities/gestion';
import { OrganoFinanciador } from '../../../entities/organofinanciador';
import { EscalaSalarial } from '../../../entities/escalasalarial';

@Injectable({
  providedIn: 'root'
})
export class DestalleescalasalarialService {

  private host = `${host_local}/api/detalleEscalaSalarial`;
  
  constructor(private http: HttpClient) { }

  getAllDetalleEscalaSalarial(): Observable<DetalleEscalaSalarial[]> {
    return this.http.get<DetalleEscalaSalarial[]>(this.host);
  }

  createDetalleEscalaSalarial(detalleEscalaSalarial: DetalleEscalaSalarial): Observable<any>{          
    return this.http.post<any>(this.host, detalleEscalaSalarial).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);     
      })
    );
  }

  getDetalleEscalaSalarial(detalleEscalaSalarial: DetalleEscalaSalarial):Observable<any>{
    return this.http.get<any>(`${this.host}/${detalleEscalaSalarial.idDetalleEscalaSalarial}`);
  }

  getEscalaSalarialByGestionAndOrganoFinanciador(gestion: Gestion, organoFinanciador: OrganoFinanciador): Observable<EscalaSalarial[]> {
    return this.http.get<EscalaSalarial[]>(`${this.host}/escalasalarial/${gestion.idGestion}/${organoFinanciador.idOrganoFinanciador}`);
  }

  getDetalleEscalaSalarialByEscalaSalarial(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idEscalaSalarial = parametrosBusqueda["idEscalaSalarial"];
    /*************************************************************/
    return this.http.get(`${this.host}/page/${page}/${idEscalaSalarial}`).pipe(
      tap((response: any) => {
        (response.content as DetalleEscalaSalarial[]).forEach((detalleEscalaSalarial) => {});
      }),
      map((response: any) => {
        (response.content as DetalleEscalaSalarial[]).map((detalleEscalaSalarial) => {
          return detalleEscalaSalarial;
        });
        return response;
      }),
      tap((response) => {
        (response.content as DetalleEscalaSalarial[]).forEach((detalleEscalaSalarial) => {});
      })
    );
  }

  getDetalleEscalaSalarialDisponible(idEscalaSalarial: number): Observable<DetalleEscalaSalarial[]> {
    return this.http.get<DetalleEscalaSalarial[]>(`${this.host}/disponibles/${idEscalaSalarial}`);
  }
}

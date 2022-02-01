import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { host_local } from '../../../config/constantes';
import { OrganoFinanciador } from '../../../entities/organofinanciador';
import Swal from 'sweetalert2';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';

@Injectable({
  providedIn: 'root'
})
export class OrganofinanciadorService {

  private host = `${host_local}/api/organofinanciador`;
  
  constructor(private http: HttpClient) { }

  getAllOrganoFinanciadores(): Observable<OrganoFinanciador[]> {
    return this.http.get<OrganoFinanciador[]>(this.host);
  }

  getOrganoFinanciador(idOrganoFinanciador: number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idOrganoFinanciador}`);
  }
  
  createOrganoFinanciador(organoFinanciador: OrganoFinanciador): Observable<any>{          
    return this.http.post<any>(this.host, organoFinanciador).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);     
      })
    );
  }

  updateOrganoFinanciador(organoFinanciador: OrganoFinanciador):Observable<any> {
    return this.http.put<any>(`${this.host}/${organoFinanciador.idOrganoFinanciador}`, organoFinanciador).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al editar ', e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getBuscarOrganoFinanciador(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idFuenteFinanciamiento = parametrosBusqueda["idFuenteFinanciamiento"];   
    /*************************************************************/
   return this.http.get(`${this.host}/${page}/${idFuenteFinanciamiento}`).pipe(
     tap((response: any) => {
       (response.content as FuenteFinanciamiento[]).forEach(cargo => {});
     }),
     map((response: any) => {
       (response.content as FuenteFinanciamiento[]).map(cargo => {
         return cargo;
       });
       return response;
     }),
     tap(response => {
       (response.content as FuenteFinanciamiento[]).forEach(cargo => {});
     })
   );
  }

  getOrganoFinanciadorByFuenteFinanciamiento(fuenteFinanciamiento: FuenteFinanciamiento): Observable<OrganoFinanciador[]> {
    return this.http.get<OrganoFinanciador[]>(`${this.host}/fuente/${fuenteFinanciamiento.idFuenteFinanciamiento}`);
  }
}

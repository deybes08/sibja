import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { RegistroFacialBiometrica } from '../../../entities/registrofacialbiometrica';
import { host_appReloj } from '../../../config/constantes';
import { catchError } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})

export class FacialService {
  
  private host_appReloj=`${host_appReloj}/api/registrofacialbio`;
  
  constructor(private http: HttpClient) { }

  getAllFaciales(): Observable<RegistroFacialBiometrica[]> {
    return this.http.get<RegistroFacialBiometrica[]>(this.host_appReloj);
  }

  deleteFacial(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host_appReloj}/${id}`).pipe(
      catchError(e=>{
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  createFacial(facial:RegistroFacialBiometrica):Observable<any>{
    return this.http.post<any>(this.host_appReloj, facial).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  updateFacial(facial:RegistroFacialBiometrica):Observable<any>{
    return this.http.put<any>(`${this.host_appReloj}/${facial.idfacialbiometrica}`, facial).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }
}
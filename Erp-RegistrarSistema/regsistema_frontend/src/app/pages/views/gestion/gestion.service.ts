import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Gestion } from '../../../entities/gestion';
import swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class GestionService {

  private host=`${environment.host}/api/gestion`;
  
  constructor(private http: HttpClient) { }

  getAllGestion(): Observable<Gestion[]> {
    return this.http.get<Gestion[]>(this.host);
  }

  createGestion(gestion:Gestion):Observable<any>{
    return this.http.post<any>(`${this.host}`, gestion).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateGestion(gestion:Gestion):Observable<any>{
    return this.http.put<any>(`${this.host}/${gestion.idGestion}`, gestion).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteGestion(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getGestion(): Observable<Gestion> {
    return this.http.get<Gestion>(`${this.host}/vigente`);
  }
}

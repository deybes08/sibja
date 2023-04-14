import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoFamilia } from '../../../../entities/suppv/tipoFamilia';

@Injectable({
  providedIn: 'root'
})
export class TipoFamiliaService {

  private host=`${environment.host}/api/tipoFamilia`;

  constructor(private http: HttpClient) { }

  createTipoFamilia(tipoFamilia: TipoFamilia):Observable<any>{
    return this.http.post<any>(`${this.host}`, tipoFamilia).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Crear',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  updateTipoFamilia(tipoFamilia: TipoFamilia):Observable<any>{
    return this.http.put<any>(`${this.host}/${tipoFamilia.idTipoFamilia}`, tipoFamilia).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Editar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  deleteTipoFamilia(id:number):Observable<any>{
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  getTipoFamiliaByDescripcion(buscar: string, page: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${page}/${buscar}`);
  }
}

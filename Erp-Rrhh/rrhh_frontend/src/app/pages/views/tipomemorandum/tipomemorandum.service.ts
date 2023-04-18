import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { TipoMemorandum } from '../../../entities/tipomemorandum';

@Injectable({
  providedIn: 'root'
})
export class TipomemorandumService {

  private host = `${environment.host}/api/tipomemorandum`;
  
  constructor(private http: HttpClient) { }

  getAllTipoMemorandum(): Observable<TipoMemorandum[]> {
    return this.http.get<TipoMemorandum[]>(this.host);
  }

  getAllTipoMemorandumAdministrativo(): Observable<TipoMemorandum[]> {
    return this.http.get<TipoMemorandum[]>(`${this.host}/administrativo`);
  }

  getTipoMemorandumGrupoTrue(tipo: string): Observable<TipoMemorandum[]> {
    return this.http.get<TipoMemorandum[]>(`${this.host}/grupoTrue/${tipo}`);
  }

  getTipoMemorandumGrupoFalse(tipo: string): Observable<TipoMemorandum[]> {
    return this.http.get<TipoMemorandum[]>(`${this.host}/grupoFalse/${tipo}`);
  }

  createTipoMemorandum(tipoMemorandum: TipoMemorandum): Observable<any> {
    return this.http.post<any>(this.host, tipoMemorandum).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateTipoMemorandum(tipoMemorandum: TipoMemorandum): Observable<any> {
    return this.http.put<any>(`${this.host}/${tipoMemorandum.idTipoMemorandum}`, tipoMemorandum).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteTipoMemorandum(tipoMemorandum: TipoMemorandum): Observable<any> {
    return this.http.delete<any>(`${this.host}/${tipoMemorandum.idTipoMemorandum}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}

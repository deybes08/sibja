import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Memorandum } from '../../../entities/memorandum';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';

@Injectable({
  providedIn: 'root'
})
export class MemorandumService {

  private host = `${environment.host}/api/memorandum`;

  constructor(private http: HttpClient) { }

  getAllMemorandum(): Observable<Memorandum[]> {
    return this.http.get<Memorandum[]>(this.host);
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
        (response.content as Memorandum[]).forEach(Memorandum => {});
      })
    );
  }

  getMemorandumDesignacionByTipoMemorandum(page: number, idTipoMemorandum: number, idFilePersonal: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/designacion/page/${page}/${idTipoMemorandum}/${idFilePersonal}/${buscar}`).pipe(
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
        (response.content as MemorandumDesigancion[]).forEach(MemorandumDesigancion => {});
      })
    );
  }
}

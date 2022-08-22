import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { PaqueteDepartamento } from '../../../entities/paqueteDepartamento';
import { Departamento } from '../../../entities/departamento';
import { Paquete } from '../../../entities/paquete';

@Injectable({
  providedIn: 'root'
})
export class PaqueteDepartamentoService {

  private host = `${environment.host}/api/paqueteDepartamento`;

  constructor(private http: HttpClient) { }

  getAllPaqueteDepartamento(): Observable<PaqueteDepartamento[]> {
    return this.http.get<PaqueteDepartamento[]>(this.host);
  }

  getAllPaqueteDepartamentos(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as PaqueteDepartamento[]).forEach(paqueteDepartamento => {});
      }),
      map((response: any) => {
        (response.content as PaqueteDepartamento[]).map(paqueteDepartamento => {
          return paqueteDepartamento;
        });
        return response;
      }),
      tap(response => {
        (response.content as PaqueteDepartamento[]).forEach(paqueteDepartamento => {});
      })
    );
  }

  createPaqueteDepartamento(paqueteDepartamento: PaqueteDepartamento): Observable<any> {
    return this.http.post<any>(this.host, paqueteDepartamento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updatePaqueteDepartamento(paqueteDepartamento: PaqueteDepartamento): Observable<any> {
    return this.http.put<any>(`${this.host}/${paqueteDepartamento.idPaqueteDepartamento}`, paqueteDepartamento).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deletePaqueteDepartamento(paqueteDepartamento: PaqueteDepartamento): Observable<any> {
    return this.http.delete<any>(`${this.host}/${paqueteDepartamento.idPaqueteDepartamento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getAlllistaPaquetes(paquete: Paquete): Observable<any> {
    return this.http.get(this.host + '/listaPaquetes/' + paquete.idPaquete);
  }

  getAllListaPorDepartamento(idDepartamento: number): Observable<any> {
    return this.http.get(this.host + '/listaPorDepartamento/' + idDepartamento);
  }
}

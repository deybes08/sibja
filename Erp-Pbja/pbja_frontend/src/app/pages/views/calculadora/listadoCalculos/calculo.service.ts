import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { Calculo } from '../../../../entities/calculadora/calculo';
@Injectable({
  providedIn: 'root'
})
export class CalculoService {

  private host = `${environment.host}/api/calculo`;
  private host1 = `${environment.host}/api`;
  constructor(private http: HttpClient) { }

  getAllCalculos(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as Calculo[]).forEach(calculo => {});
      }),
      map((response: any) => {
        (response.content as Calculo[]).map(calculo => {
          return calculo;
        });
        return response;
      }),
      tap(response => {
        (response.content as Calculo[]).forEach(calculo => {});
      })
    );
  }

   
  getCalculoGestograma(primerControl:string,fum:string): Observable<any> {
    return this.http.get<any>(`${this.host1}/cronogramaGestacional/calculadora/${primerControl}/${fum}`).pipe(
      catchError(e => {
        swal.fire('Ocurrio un error al obtener los datos', '<b>'+e.error.message+'<b>', 'error');
        return throwError(e);
      })
    );
  }
 
}

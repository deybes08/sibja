import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { Calculo } from '../../../../entities/calculadora/calculo';
import { detalleCalculo } from '../../../../entities/calculadora/detalleCalculo';
@Injectable({
  providedIn: 'root'
})
export class CalculoService {

  private host = `${environment.host}/api/calculo`;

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

  getDetalleCalculoById(id: number): Observable<detalleCalculo[]> {
    return this.http.get<detalleCalculo[]>(`${this.host}/detalleCalculo/${id}`);
  }

  createCalculo(calculo: Calculo): Observable<any> {
    return this.http.post<any>(`${this.host}`, calculo);
  }
  
}

import { Paquete } from './../../../../entities/suppv/paquete';
import { EntidadBancaria } from './../../../../entities/bja/entidadBancaria';
import { environment } from './../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { map, tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class EntidadBancariaService {

  private host = `${environment.host}/api/entidadbancaria`
  constructor(private http:HttpClient) { }

  getAllEntidadBancaria(page: number): Observable<any> {
    return this.http.get(this.host + '/page/' + page).pipe(
      tap((response: any) => {
        (response.content as EntidadBancaria[]).forEach(entidad => {});
      }),
      map((response: any) => {
        (response.content as Paquete[]).map(entidad => {
          return entidad;
        });
        return response;
      }),
      tap(response => {
        (response.content as EntidadBancaria[]).forEach(entidad => {});
      })
    );
  }
}

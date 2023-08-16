import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ActivacionSubsidio } from '../../../../entities/suppv/ActivacionSubsidio';
import { map, tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class ActivacionSubsidioService {

  private host = `${environment.host}/api/activacionSubsidio`;

  constructor(private http: HttpClient) { }

  getFindActivaciones(page: number, idGestion: number, buscar: string): Observable<any> {
    return this.http.get(`${this.host}/page/${page}/${idGestion}/${buscar}`).pipe(
      tap((response: any) => {
        (response.content as ActivacionSubsidio[]).forEach(activacionSubsidio => {});
      }),
      map((response: any) => {
        (response.content as ActivacionSubsidio[]).map(ActivacionSubsidio => {
          return ActivacionSubsidio;
        });
        return response;
      }),
      tap(response => {
        (response.content as ActivacionSubsidio[]).forEach(ActivacionSubsidio => {});
      })
    );
  }
}

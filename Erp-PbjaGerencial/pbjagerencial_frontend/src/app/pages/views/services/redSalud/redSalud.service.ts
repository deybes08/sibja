import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { RedSalud } from '../../../../entities/redSalud';

@Injectable({
  providedIn: 'root'
})
export class RedSaludService {

private host = `${environment.host}/api/redSalud`;
  
constructor(private http: HttpClient) { }

getAllRedSaluds(iddepartamento:number): Observable<RedSalud[]> {
  if(iddepartamento.toString() !== 'undefined')
  return this.http.get<RedSalud[]>(`${this.host}/${iddepartamento}`);
}
}

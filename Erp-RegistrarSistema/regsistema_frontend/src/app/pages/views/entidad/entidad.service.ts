import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Entidad } from '../../../entities/entidad';

@Injectable({
  providedIn: 'root'
})
export class EntidadService {

  private host=`${environment.host}/api/entidad`;
  
  constructor(private http: HttpClient) { }

  getAllEntidad(): Observable<Entidad[]> {
    return this.http.get<Entidad[]>(this.host);
  }
}

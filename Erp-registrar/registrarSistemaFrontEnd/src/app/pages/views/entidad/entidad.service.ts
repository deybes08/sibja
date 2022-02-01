import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { host } from '../../../config/constantes';
import { Entidad } from '../../../entities/entidad';

@Injectable({
  providedIn: 'root'
})
export class EntidadService {
  private host = `http://localhost:8782/appeo/api/entidad`;
  
  constructor(private http: HttpClient) { }

  getAllEntidad(): Observable<Entidad[]> {
    return this.http.get<Entidad[]>(this.host);
  }
}

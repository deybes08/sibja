import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Infraestructura } from '../../../entities/Infraestructura';

@Injectable({
  providedIn: 'root'
})
export class InfraestructuraService {

  private host = `${environment.host_rrhh}/api/infraestructura`;
    
    constructor(private http: HttpClient) { }

    getAllInfraestructuraActivos():Observable<Infraestructura[]>{
      return this.http.get<Infraestructura[]>(`${this.host}/activos`) 
    }
}

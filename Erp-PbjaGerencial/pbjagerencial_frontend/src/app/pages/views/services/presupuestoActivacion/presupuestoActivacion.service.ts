import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { PresupuestoActivacion } from '../../../../entities/presupuestoActivacion';

@Injectable({
  providedIn: 'root'
})
export class PresupuestoActivacionService {

  private host = `${environment.host}/api/presupuestoActivacion`;
  
  constructor(private http: HttpClient) { }

  getAllPresupuestoActivacion(depto:string): Observable<PresupuestoActivacion> {
    return this.http.get<PresupuestoActivacion>(`${this.host}/${depto}`);
  }

  getAllPresupuestoActivacionGestion(depto:string,gestion:string): Observable<PresupuestoActivacion> {
    return this.http.get<PresupuestoActivacion>(`${this.host}/gestion/${depto}/${gestion}`);
  }
}

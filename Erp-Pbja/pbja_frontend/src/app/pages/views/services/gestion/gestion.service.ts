import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Gestion } from '../../../../entities/bja/Gestion';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class GestionService {

  private host=`${environment.host_registrarSistema}/api/gestion`;
  
  constructor(private http: HttpClient) { }

  getAllGestion(): Observable<Gestion[]> {
    return this.http.get<Gestion[]>(`${this.host}/orderDesc`);
  }
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { MadresSuppvMigracion } from '../../../entitiesSecondary/MadresSuppvMigracion';

@Injectable({
  providedIn: 'root'
})
export class MadresSuppvMigracionService {

  private host = `${environment.host}/api/madresSuppvMigracion`;

  constructor(private http: HttpClient) { }

  getbuscaGestanteSuppvMigrado(idMadre: Number): Observable<MadresSuppvMigracion[]> {
    return this.http.get<MadresSuppvMigracion[]>(`${this.host}/buscaGestanteSuppv/${idMadre}`);
  }
}

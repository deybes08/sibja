import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { GestionSuppvDTO } from '../../../../entities/sibja/gestionSuppv';

@Injectable({
  providedIn: 'root'
})
export class SuppvDTOService {

  private host = `${environment.host}/api/suppv`;

  constructor(private http: HttpClient) { }

  getAllYearsSuppv(): Observable<GestionSuppvDTO[]> {
    return this.http.get<GestionSuppvDTO[]>(`${this.host}/yearsSuppv`);
  }

}

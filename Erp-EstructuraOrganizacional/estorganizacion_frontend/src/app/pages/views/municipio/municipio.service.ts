import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Municipio } from '../../../entities/Municipio';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host=`${environment.host}/api/municipio`;

  constructor(private http: HttpClient) { }

  getMunicipiosSinAsignar(idDepartamento: number, idOrganigramaDetalle: number): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/sinAsignar/${idDepartamento}/${idOrganigramaDetalle}`);
  }
}

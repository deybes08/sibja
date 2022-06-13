import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Municipio } from '../../../../entities/municipio';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host = `${environment.host}/api/municipio`;
  
  constructor(private http: HttpClient) { }

  getAllMunicipios(idprovincia:number): Observable<Municipio[]> {
    if(idprovincia.toString() !== 'undefined')
    return this.http.get<Municipio[]>(`${this.host}/${idprovincia}`);
  }


}

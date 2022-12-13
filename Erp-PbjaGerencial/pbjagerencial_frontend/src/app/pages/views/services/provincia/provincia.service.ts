import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { Provincia } from '../../../../entities/provincia';

@Injectable({
  providedIn: 'root'
})
export class ProvinciaService {

  private host = `${environment.host}/api/provincia`;
  
  constructor(private http: HttpClient) { }

  getAllProvincias(codigoDepartamento:number): Observable<Provincia[]> {
    if(codigoDepartamento.toString() !== 'undefined')
    return this.http.get<Provincia[]>(`${this.host}/${codigoDepartamento}`);
  }


}

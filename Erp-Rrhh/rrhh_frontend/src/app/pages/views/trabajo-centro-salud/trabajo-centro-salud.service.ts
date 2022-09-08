import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs-compat';
import { environment } from '../../../../environments/environment';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import { TrabajoCentroSalud } from '../../../entities/TrabajoCentroSalud';

@Injectable({
  providedIn: 'root'
})
export class TrabajoCentroSaludService {

  private host = `${environment.host}/api/trabajoCentroSalud`;

  constructor(private http: HttpClient) { }

  getAllCentrosSaludAsignados(asignacionCentroSalud: AsignacionCentroSalud): Observable<TrabajoCentroSalud[]> {
    return this.http.get<TrabajoCentroSalud[]>(`${this.host}/asignados/${asignacionCentroSalud.idAsignacionCentroSalud}`);
  }
}

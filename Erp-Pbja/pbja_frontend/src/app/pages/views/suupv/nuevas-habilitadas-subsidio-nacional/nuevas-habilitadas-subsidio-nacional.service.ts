import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class NuevasHabilitadasSubsidioNacionalService {

  private host = `${environment.host}/api`;

  constructor(private http: HttpClient) { }

  postReporteNuevasInscritasNacionalPdf(parametro: NuevasInscritas): Observable<any> {
    return this.http.post<any>(`${this.host}/newRegisteredNational`, parametro, httpOptionsPDF);
  }
}

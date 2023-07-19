import { Injectable } from '@angular/core';
import { environment } from '../../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { Observable } from 'rxjs';
import { httpOptionsPDF } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class SubsidioDetalleGeneralService {

  private host = `${environment.host}/api/subsidio`;

  constructor(private http: HttpClient) { }

  postReporteSubsidioMedicoPdf(parametro: NuevasInscritas): Observable<any> {
    return this.http.post<any>(`${this.host}/medico`, parametro, httpOptionsPDF);
  }
}

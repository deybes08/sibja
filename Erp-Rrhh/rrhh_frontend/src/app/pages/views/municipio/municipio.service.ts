import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Medico } from '../../../entities/Medico';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';
import { Municipio } from '../../../entities/Municipio';
import { Provincia } from '../../../entities/Provincia';

@Injectable({
  providedIn: 'root'
})
export class MunicipioService {

  private host=`${environment.host_registrarSistema}/api/municipio`;

  constructor(private http: HttpClient) { }

  getAllMunicipiosActivos(provincia: Provincia): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/activos/${provincia.idProvincia}`);
  }

  getAllMunicipiosLibres(memorandumDesignacion: MemorandumDesigancion, provincia: Provincia): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/asignadosByMemorandum/${memorandumDesignacion.idMemorandum}/${provincia.idProvincia}`);
  }

  getAllMunicipiosAsignados(medico: Medico): Observable<Municipio[]> {
    return this.http.get<Municipio[]>(`${this.host}/asignados/${medico.idpersona}`);
  }
}

import { environment } from './../../../../../environments/environment';
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { GestionSuppvDTO } from '../../../../entities/suppv/gestionSuppvDTO';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
  })
export class SaneamientoService {

    private host = `${environment.host}/api/saneamiento`;

    constructor(private http: HttpClient) { }
  
    getGestionesSuppv(): Observable<GestionSuppvDTO[]> {
      return this.http.get<GestionSuppvDTO[]>(`${this.host}/gestionSuppv`);
    }

    /*getAllBeneficiariosSuppv(page:number,idCentroSalud:number): Observable<any> {
      return this.http.get<any>(`${this.host}/beneficiariosSuppv/${page}/${idCentroSalud}`);
    }*/
    //prueba
    getAllBeneficiariosSuppv(page:number,idCentroSalud:number): Observable<any> {
      return this.http.get<any>(`${this.host}/beneficiariosSuppv`);
    }

    getAllFormulariosSuppvVerificados(idbeneficiario:number): Observable<any> {
      return this.http.get<any>(`${this.host}/beneficiariosSuppvVerificados`);
    }
}

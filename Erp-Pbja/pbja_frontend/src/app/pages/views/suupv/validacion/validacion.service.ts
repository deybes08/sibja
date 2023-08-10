import { environment } from '../../../../../environments/environment';
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { GestionSuppvDTO } from '../../../../entities/suppv/gestionSuppvDTO';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Subsidio } from '../../../../entities/suppv/subsidio';

@Injectable({
    providedIn: 'root'
  })
export class ValidacionService {

    private host = `${environment.host}/api/suppvDTO`;

    constructor(private http: HttpClient) { }
  
    getGestionesSuppv(): Observable<GestionSuppvDTO[]> {
      return this.http.get<GestionSuppvDTO[]>(`${this.host}/gestionSuppv`);
    }

    getAllBeneficiariosSuppv(page:number,gestion:String,codigo:String,buscar:String, verificado:String): Observable<any> {
      return this.http.get<any>(`${this.host}/beneficiariosSuppv/${page}/${gestion}/${codigo}/${buscar}/${verificado}`);
    }

    getAllFormulariosSuppv(gestion:String,idmadre:number): Observable<any> {
      return this.http.get<any>(`${this.host}/formulariosSuppv/${gestion}/${idmadre}`);
    }

    getAllDetalleFormulariosSuppv(gestion:String,idmadre:number): Observable<any> {
      return this.http.get<any>(`${this.host}/detalleFormulariosSuppv/${gestion}/${idmadre}`);
    }

    updateFormularioSuppv(subsidio: Subsidio, idformulario:number, estado:string): Observable<any> {
      return this.http.put<any>(`${this.host}/updateFormularioSuppv/${idformulario}/${estado}`,subsidio).pipe(
        catchError(e => {
          console.log(e.error.mensaje);
          return throwError(e);
        })
      );
    }
}

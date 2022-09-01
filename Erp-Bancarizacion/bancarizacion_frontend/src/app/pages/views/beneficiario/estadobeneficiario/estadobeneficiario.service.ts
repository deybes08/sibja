import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';

@Injectable({
    providedIn: 'root'
})
export class EstadobeneficiarioService {

    private host = `${environment.host}/api/estadoBeneficiario`;

    constructor(private http: HttpClient) { }

    getControlesActivadosUltimaActivacionPaginado(page:number,busqueda:string): Observable<any> {
        return this.http.get<any>(`${this.host}/findAllControlesActivadosUltimaActivacion/${page}/${busqueda}`);
    }

    getfindAllControlesPagadosAbonoPaginado(page:number,busqueda:string): Observable<any> {
        return this.http.get<any>(`${this.host}/findAllControlesPagadosAbono/${page}/${busqueda}`);
    }

    getfindAllControlesObservadosAbonoPaginado(page:number,busqueda:string): Observable<any> {
        return this.http.get<any>(`${this.host}/findAllControlesObservadosAbono/${page}/${busqueda}`);
    }

}

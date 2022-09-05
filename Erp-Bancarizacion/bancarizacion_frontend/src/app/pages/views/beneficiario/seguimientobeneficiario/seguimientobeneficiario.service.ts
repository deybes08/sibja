import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';

@Injectable({
    providedIn: 'root'
})
export class SeguimientobeneficiarioService {

    private host = `${environment.host}/api/seguimientoBeneficiario`;

    constructor(private http: HttpClient) { }

    getfindAllCorresponsabilidadBeneficiario(idbeneficiario:number): Observable<any> {
        return this.http.get<any>(`${this.host}/findAllCorresponsabilidadBeneficiario/${idbeneficiario}`);
    }

}

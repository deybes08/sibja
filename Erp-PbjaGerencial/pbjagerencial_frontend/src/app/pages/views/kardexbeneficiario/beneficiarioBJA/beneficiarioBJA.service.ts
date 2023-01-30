import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';

@Injectable({
    providedIn: 'root'
})
export class BeneficiarioBJAService {

    private host = `${environment.host}/api/personaBJA`;

    constructor(private http: HttpClient) { }

    getfindAllBeneficiarioBJA(carnet:String,fechanacimiento:String): Observable<any> {
        return this.http.get<any>(`${this.host}/findAllBeneficiario/${carnet}/${fechanacimiento}`);
    }

}

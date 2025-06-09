import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';

@Injectable({
    providedIn: 'root'
})
export class BeneficiarioExtService {

    private host = `${environment.host_gerencial}/api/beneficiarioExt`;

    constructor(private http: HttpClient) { }

    getfindAllBeneficiarioExtBJA(carnet:String,fechanacimiento:String): Observable<any> {
        return this.http.get<any>(`${this.host}/findBeneficiario/${carnet}/${fechanacimiento}`);
    }

     getfindAllBeneficiarioCiExtBJA(carnet:String): Observable<any> {
        return this.http.get<any>(`${this.host}/findBeneficiarioCi/${carnet}`);
    }

}

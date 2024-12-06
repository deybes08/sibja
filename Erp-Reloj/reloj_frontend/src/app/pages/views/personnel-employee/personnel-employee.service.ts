import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { PersonnelEmployee } from '../../../entities/PersonnelEmployee';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class PersonnelEmployeeService {

  private host = `${environment.host_appReloj}/api/personnelEmployee`;

  constructor(private http: HttpClient) { }

  getAllPersonnelEmployeeByBiometrico(id: number): Observable<PersonnelEmployee[]> {
    return this.http.get<PersonnelEmployee[]>(`${this.host}/biometrico/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        return throwError(e);
      }))
  }
}

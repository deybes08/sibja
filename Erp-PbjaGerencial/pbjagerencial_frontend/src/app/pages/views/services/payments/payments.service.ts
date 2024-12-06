import { HttpClient, HttpEvent, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PaymentsService {

  private host = `${environment.host_observations}/api/payments`;

  constructor(private http: HttpClient) { }

  getlistBeneficiaryPayments(ci:string): Observable<any> {
      return this.http.get<any>(`${this.host}/listBeneficiaryPayments/${ci}`);
  }

  getlistDoubleBeneficiaryPayments(ci:string): Observable<any> {
    return this.http.get<any>(`${this.host}/listDoubleBeneficiaryPayments/${ci}`);
}

}

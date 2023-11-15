import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from './../../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AmpliacionService {

  private host=`${environment.host}/api/ampliacion`;

  constructor(private http: HttpClient) { }

  getHistorialAmpliaciones(id:number): Observable<any[]> {
    return this.http.get<any[]>(`${this.host}/${id}`);
  }

  obtenerPdf(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/obtenerPDF/${id}`);
  }

  deleteAmpliacion(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`);
  }

}

import { HttpClient, HttpEvent, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Madre } from '../../../entities/madre'; 

@Injectable({
  providedIn: 'root'
})
export class ReporteService {

  private host = `${environment.host}/api/reporte`;
  
  constructor(private http: HttpClient) { }

  getMadresInscritasPaginado(page:number,busqueda:string,departamento:string): Observable<any> {
    return this.http.get<any>(`${this.host}/findAllMadresInscritas/${page}/${busqueda}/${departamento}`);
  }

}

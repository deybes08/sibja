import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from './../../../../../environments/environment';
import { PaqueteHabilitado } from '../../../../entities/suppv/paqueteHabilitado';
import { PaqueteHabilitadoDTO } from '../../../../entities/suppv/paqueteHabilitadoDTO';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class FirmaDigitalService {

  private host = `${environment.host}/api/firmaDigital`;
  private hostJacobitus = `${environment.hostJacobitus}`;

  constructor(private http: HttpClient, private router: Router) { }

  verificarStatus(): Observable<any> {
    return this.http.get<any>(`${this.hostJacobitus}/status`);
  }


//   getPaqueteHablitado(id: number): Observable<any> {
//     return this.http.get<any>(`${this.host}/${id}`);
//   }

}

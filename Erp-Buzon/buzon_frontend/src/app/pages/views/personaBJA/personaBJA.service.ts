import {HttpClient} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import Swal from 'sweetalert2';
import {environment} from '../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PersonaBJAService {

  private host = `${environment.host}/api/persona`;

  constructor(private http: HttpClient) {
  }

  getAllPersonasBja(page: number, buscar: string): Observable<any> {
    return this.http.get<any>(`${this.host}/PersonasBja/${page}/${buscar}`);
  }
}

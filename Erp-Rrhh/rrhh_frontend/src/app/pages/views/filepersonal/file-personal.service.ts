import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {FilePersonal} from '../../../entities/filepersonal';

@Injectable({
  providedIn: 'root'
})
export class FilePersonalService {

  private host = `${environment.host}/api/filepersonal`;
  constructor(private http: HttpClient) { }

  getFilePersonalUsuario(idUsuario: number): Observable<FilePersonal> {
    return this.http.get<FilePersonal>(`${this.host}/${idUsuario}`);
  }
}

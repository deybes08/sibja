import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';

@Injectable({
    providedIn: 'root'
  })
export class PersonaBJAService {

    private host = `${environment.host}/api/persona`;
  
    constructor(private http: HttpClient) { }
  
    
}

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../../../../Erp-Pbja/pbja_frontend/src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class BeneficiaryService {

  private host = `${environment.host}/api/kardexBeneficiario`;

  constructor() { }

}

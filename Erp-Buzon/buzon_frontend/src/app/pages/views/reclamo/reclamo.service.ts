import { Injectable } from '@angular/core';
import {environment} from '../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ReclamoService {

  private host = `${environment.host}/api/reclamo`;
  constructor() { }
}

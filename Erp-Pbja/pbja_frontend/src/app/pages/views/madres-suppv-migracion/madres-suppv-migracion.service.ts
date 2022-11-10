import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import swal from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { MadresSuppvMigracion } from '../../../entitiesSecondary/MadresSuppvMigracion';

@Injectable({
  providedIn: 'root'
})
export class MadresSuppvMigracionService {

  private host = `${environment.host}/api/madresSuppvMigracion`;

  constructor(private http: HttpClient) { }

  getbuscaGestanteSuppvMigrado(idMadre: Number): Observable<MadresSuppvMigracion[]> {
    return this.http.get<MadresSuppvMigracion[]>(`${this.host}/buscaGestanteSuppv/${idMadre}`);
  }

  updateGestanteSuppvMigrado(fum: Date, idMadre: Number): Observable<any> {
    return this.http.put<any>(`${this.host}/${fum}/${idMadre}`, null).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  // getPruebaSedem(): Observable<pruebaSedem[]> {
  //   let headers = new HttpHeaders();
  //   headers.set('Content-Type','application/json'); //o setItem()
  //   let params = new HttpParams();
  //   params.set('passport'
  //   , 'ewAiAE4ATwBNAEIAUgBFAF8AVQBTAFUAQQBSAEkATwAiADoAIgBBAEQATQBJAE4ASQBTAFQAUgBBAEQATwBSACAAQQBEAE0ASQBOAEkAUwBUAFIAQQBEAE8AUgAgAEEARABNAEkATgBJAFMAVABSAEEARABPAFIAIgAsACIASQBEAFMARQBHAF8AUABFAFIAUwBPAE4AQQBfAEUAWABUACIAOgAxACwAIgBOAE8ATQBCAFIARQBTACIAOgAiAEEARABNAEkATgBJAFMAVABSAEEARABPAFIAIgAsACIAQQBQAF8AUABBAFQARQBSAE4ATwAiADoAIgBBAEQATQBJAE4ASQBTAFQAUgBBAEQATwBSACIALAAiAEEAUABfAE0AQQBUAEUAUgBOAE8AIgA6ACIAQQBEAE0ASQBOAEkAUwBUAFIAQQBEAE8AUgAiACwAIgBOAFIATwBfAEMASQAiADoAIgAxADAAMAAwACIALAAiAEkARABDAF8ARQBYAFAARQBEAEkARABPACIAOgAyADEALAAiAEUAWABQAEUARABJAEQATwAiADoAIgBMAEEAIABQAEEAWgAiACwAIgBVAE4ASQBEAEEARABfAEEAVQBUAE8AUgBJAFoAQQAiADoAIgBHAEUAUgBFAE4AQwBJAEEAIABEAEUAIABTAFUAQgBTAEkARABJAE8AUwAiACwAIgBVAE4ASQBEAEEARABBAFUAVABPAFIASQBaAEEAIgA6AG4AdQBsAGwALAAiAFAARQBSAEYASQBMACIAOgAiAEEARABNAEkATgBfAFMASQBTACIALAAiAEkARABTAEUARwBfAFAARQBSAEYASQBMACIAOgAxACwAIgBMAE8ARwBJAE4AIgA6ACIAQQBEAE0ASQBOACIALAAiAEkARABTAEUARwBfAFUAUwBVAEEAUgBJAE8AXwBTAEkAUwBUAEUATQBBACIAOgAxACwAIgBJAEQARwBFAE4AXwBJAE4AUwBUAEkAVABVAEMASQBPAE4AUwBVAEMAVQBSAFMAQQBMACIAOgAxADEALAAiAFMAVQBDAFUAUgBTAEEATAAiADoAIgBTAE8AUABPAEMAQQBDAEgASQAgAEMARQBOAFQAUgBBAEwAIABMAEEAIABQAEEAWgAiACwAIgBJAEQARwBFAE4AXwBJAE4AUwBUAEkAVABVAEMASQBPAE4AIgA6ADUALAAiAEkATgBTAFQASQBUAFUAQwBJAE8ATgAiADoAIgBHAEUAUgBFAE4AQwBJAEEAIABEAEUAIABTAFUAQgBTAEkARABJAE8AUwAiACwAIgBJAEQARwBFAE4AXwBVAEIASQBDAEEAQwBJAE8ATgAiADoAMgAsACIAVQBCAEkAQwBBAEMASQBPAE4AIgA6ACIATABBACAAUABBAFoAIgAsACIARgBFAEMASABBAF8AQwBSAEUAQQBDAEkATwBOACIAOgAiADAAMAAwADEALQAwADEALQAwADEAVAAwADAAOgAwADAAOgAwADAAIgAsACIAQwBBAE0AQgBJAEEAUgBfAFAAQQBTAFMAVwBPAFIARAAiADoAZgBhAGwAcwBlACwAIgBTAHQAYQB0AGUAIgA6ADAALAAiAFUAbgBpAGQAYQBkAEUAagBlAGMAdQB0AG8AcgBhACIAOgBuAHUAbABsACwAIgBJAG4AcwB0AGkAdAB1AGMAaQBvAG4AIgA6AG4AdQBsAGwALAAiAE0AbwBkAHUAbABvACIAOgBuAHUAbABsACwAIgBTAGkAcwB0AGUAbQBhACIAOgBuAHUAbABsACwAIgBHAGUAcwB0AGkAbwBuACIAOgBuAHUAbABsACwAIgBVAHMAdQBhAHIAaQBvACIAOgBuAHUAbABsACwAIgBVAHIAbAAiADoAbgB1AGwAbAB9AA==');


  //   return this.http.get<pruebaSedem[]>(
  //     `https://api-pruebas.sedem.gob.bo/apipedido//api/Bono/obtieneEntregaPaqueteFecha?pFecha=01/09/2022`
  //     , {headers: headers, params: params});
  // }
}

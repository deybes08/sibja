
import { catchError } from 'rxjs/operators';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { TempInaguracion } from '../../../../entities/tempInaguracion';
import Swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class TableroDepartamentoService {

  private host = `${environment.host}/api/tempInaguracion`;

  constructor(private http: HttpClient) { }

  getTempInaguracionActivos(gestion:string): Observable<TempInaguracion[]> {
    return this.http.get<TempInaguracion[]>(`${this.host}/activos/${gestion}`);
  }

  createTempInaguracion(tempInaguracion: TempInaguracion): Observable<any>{    
    return this.http.post<any>(`${this.host}`,tempInaguracion).pipe(
      catchError((e) => {
        console.error(e.error.mensaje);
        Swal.fire("No se pudo Registrar","No se pudo registrar al Beneficiario","warning");
        return throwError(e);
      })
    );
  }

  updateTempInaguracion(tempInaguracion: TempInaguracion): Observable<any>{    
    return this.http.put<any>(`${this.host}/${tempInaguracion.idTmpTemporal}`, tempInaguracion).pipe(
      catchError((e)=>{
        console.error(e.error.mensaje);
        Swal.fire("No se pudo Modificar","No se pudo Modificar los datos del Beneficiario","warning");
        return throwError(e);
      })
    );
  }

}

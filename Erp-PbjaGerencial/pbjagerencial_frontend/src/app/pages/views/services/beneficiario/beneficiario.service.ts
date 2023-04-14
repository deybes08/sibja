import { HttpClient, HttpEvent, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { Beneficiario } from '../../../../entities/beneficiario';

@Injectable({
  providedIn: 'root'
})
export class BeneficiarioService {

  private host = `${environment.host_bancarizacion}/api/beneficiario`;
  
  constructor(private http: HttpClient) { }

  getBeneficiarioPaginado(page:number,busqueda:string, verificado:Boolean, departamento:string, idusuario:string): Observable<any> {
    return this.http.get<any>(`${this.host}/findAllBeneficiarios/${page}/${busqueda}/${verificado}/${departamento}/${idusuario}`);
  }

  getBeneficiarioObservadoPaginado(page:number,busqueda:string): Observable<any> {
    return this.http.get<any>(`${this.host}/findAllBeneficiariosObservados/${page}/${busqueda}`);
  }

  getBeneficiario(idbeneficiario: number):Observable<any>{
    return this.http.get<any>(`${this.host}/${idbeneficiario}`);
  }

  getBeneficiarioIdCodigoUnico(id: number, codigoUnico: number):Observable<any>{
    return this.http.get<any>(`${this.host}/CodigoUnico/${id}/${codigoUnico}`).pipe(
      catchError((e) => {
        console.error(e.error.mensaje);
        Swal.fire("Bancarizado en Gestion Anterior!","El beneficiario fue bancarizado en la Gestion Anterior por lo cual no se cuenta con los Documentos en Sistema","warning");
        return throwError(e);
      })
      );
  }  

}

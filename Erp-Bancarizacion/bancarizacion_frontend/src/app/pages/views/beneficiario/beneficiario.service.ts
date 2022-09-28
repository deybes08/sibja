import { HttpClient, HttpEvent, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Beneficiario } from '../../../entities/beneficiario';

@Injectable({
  providedIn: 'root'
})
export class BeneficiarioService {

  private host = `${environment.host}/api/beneficiario`;
  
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
  
  createBeneficiario(beneficiario: Beneficiario): Observable<any>{    
    return this.http.post<any>(`${this.host}`,beneficiario).pipe(
      catchError((e) => {
        console.error(e.error.mensaje);
        Swal.fire("No se pudo Registrar","No se pudo registrar al Beneficiario","warning");
        return throwError(e);
      })
    );
  }

  updateBeneficiario(beneficiario: Beneficiario): Observable<any>{    
    return this.http.put<any>(`${this.host}/${beneficiario.idbeneficiario}`, beneficiario).pipe(
      catchError((e)=>{
        console.error(e.error.mensaje);
        Swal.fire("No se pudo Modificar","No se pudo Modificar los datos del Beneficiario","warning");
        return throwError(e);
      })
    );
  }

  updateDocumentos(extractobancario: File,cartadesolicitud: File,beneficiario: Beneficiario):Observable<HttpEvent<{}>>{
    let formData = new FormData();
    formData.append("extractobancario",extractobancario);
    formData.append("cartadesolicitud",cartadesolicitud);
    formData.append("idbeneficiario",beneficiario.idbeneficiario.toString());

    const req = new HttpRequest('PUT',`${this.host}/documentos`, formData,{
      reportProgress:true
    });

    return this.http.request(req).pipe(
      catchError((e)=>{
        console.error(e.error.message);
        Swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

  updateDocumentosModEstadistico(extractobancario: File,cartadesolicitud: File,beneficiario: Beneficiario):Observable<HttpEvent<{}>>{
    let formData = new FormData();
    formData.append("extractobancario",extractobancario);
    formData.append("cartadesolicitud",cartadesolicitud);
    formData.append("idbeneficiario",beneficiario.idbeneficiario.toString());

    const req = new HttpRequest('PUT',`${this.host}/documentosModEstadistico`, formData,{
      reportProgress:true
    });

    return this.http.request(req).pipe(
      catchError((e)=>{
        console.error(e.error.message);
        Swal.fire('Error al Subir el Archivo ', e.error.message, 'error');
        return throwError(e);
      })
    );
  }

  deleteBeneficiario(beneficiario: Beneficiario):Observable<any> {
    return this.http.put<any>(`${this.host}/${beneficiario.idbeneficiario}`, beneficiario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        Swal.fire('Error al Eliminar ', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

}

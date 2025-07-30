import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { environment } from '../../../../../environments/environment';
import swal from 'sweetalert2';
import { formatdatepicker } from '../../../../config/constantes';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Persona } from '../../../../entities/persona';
import { FormularioDto } from '../../../../entities/suppv/Dto/DatosFormulariosSuppv';
@Injectable({
  providedIn: 'root'
})
export class BeneficiarioService {

  private host = `${environment.host}/api/beneficiario`;
  private host2 = `${environment.host}/api`;

  formatdatepicker = formatdatepicker;

  constructor(private http: HttpClient) { }

  getAllBeneficiario(): Observable<Beneficiario[]> {
    return this.http.get<Beneficiario[]>(this.host);
  }

  getBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.get<any>(`${this.host}/${beneficiario}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getBeneficiarioId(id: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al retornar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.put<any>(`${this.host}/update/${beneficiario.idpersona}`, beneficiario).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

  deleteBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.delete<any>(`${this.host}/${beneficiario.idpersona}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  createBeneficiario(beneficiario: Beneficiario): Observable<any> {
    return this.http.post<any>(`${this.host}`, beneficiario).pipe(
      catchError((e: HttpErrorResponse) => {
        if(e.status === 400) {
          console.log('Error 400: petición incorrecta');
          return throwError(e.error.error);
        } else if (e.status === 500) {
          console.log('Error', e.error.error);
          console.log('Error 500: Ocurrio un error interno');
          return throwError(e.error.error);
        } else {
          return throwError(e.error.error);
        }
      })
    );
  }

  getSearchPersonaBja(busqueda: String): Observable<any> {
    console.log('Ingreso la servicio');
    return this.http.get<any>(`${this.host}/persona/bancarizacion/${busqueda}`).pipe(
      catchError((e: HttpErrorResponse) => {
        if(e.status === 404) {
          console.log('Error 404: Recurso no encontrado');
          return throwError(e.error.mensaje);
        } else if (e.status === 500) {
          console.log('Error 500: Ocurrio un error interno');
          return throwError(e.error.mensaje);
        } else {
          return throwError(e.message);
        }
      })
    );
  }

  getBeneficiarioPostgres(buscarBeneficiario: any): Observable<any> {
    return this.http.get<any>(`${this.host}/${buscarBeneficiario.nroDocumento+buscarBeneficiario.complemento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getGestanteSqlServer(buscarBeneficiario: any): Observable<any> {

    var documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != '') {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.host2}/gestanteSuppv/buscarDos/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getGestanteV3(buscarBeneficiario: any): Observable<any> {

    var documento = buscarBeneficiario.nroDocumento;
    if(buscarBeneficiario.complemento != undefined) {
      documento = buscarBeneficiario.nroDocumento + '-' + buscarBeneficiario.complemento;
    }

    return this.http.get<any>(`${this.host2}/gestanteSuppv/buscarTres/${documento}/${buscarBeneficiario.fechaNacimiento}`).pipe(
      catchError(e => {
        swal.fire('Ocurrio un error al obtener los datos', '<b>'+e.error.error+'<b>', 'error');
        return throwError(e);
      })
    );
  }

  findBeneficiarioDisponible(nroDocumento: string): Observable<Persona[]> {
    return this.http.get<Persona[]>(`${this.host}/obtenerBeneficiariosDisponibles/${nroDocumento}`);
  }

  findBeneficiarioFormulario(idpersona: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.host2}/subsidio/FormulariosSuppv/${idpersona}`).pipe(catchError(e => {
      swal.fire('Ocurrio un error al obtener los datos', '<b>'+e.error.message+'<b>', 'error');
      return throwError(e);
    })
  );
  }

  updateFormulario(formularios: FormularioDto[]): Observable<any> {
    return this.http.put<any>(`${this.host2}/subsidio/actualizarFormulario/${formularios['idSuppv']}`, formularios).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.error, 'error');
        return throwError(e);
      })
    );
  }

}  

